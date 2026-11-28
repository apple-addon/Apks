package com.apple.android.music.playback.player.drm.fpdi;

import ai.C8535l;
import ai.InterfaceC8534k;
import android.content.Context;
import android.util.Base64;
import androidx.media3.exoplayer.drm.C9203b;
import androidx.media3.exoplayer.drm.C9205d;
import androidx.media3.exoplayer.drm.C9206e;
import androidx.media3.exoplayer.drm.C9222u;
import androidx.media3.exoplayer.drm.InterfaceC9212k;
import androidx.media3.exoplayer.drm.InterfaceC9217p;
import androidx.media3.exoplayer.drm.InterfaceC9225x;
import com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager;
import java.util.Arrays;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p047C3.C0519d0;
import p112F3.C1255m;
import p112F3.C1258p;
import p346Qa.C4776b;
import p441V3.C7034h;
import p803oi.InterfaceC21233l;
import p987z3.C25732k;
import p987z3.C25744w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;", "Landroidx/media3/exoplayer/drm/d;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "certManager", "Lkotlin/Function1;", "", "", "callback", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;Loi/l;)V", "Lz3/w;", "mediaItem", "Landroidx/media3/exoplayer/drm/k;", "get", "(Lz3/w;)Landroidx/media3/exoplayer/drm/k;", "Lz3/w$e;", "drmConfiguration", "createManager", "(Lz3/w$e;)Landroidx/media3/exoplayer/drm/k;", "Landroid/content/Context;", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "Loi/l;", "Lz3/w;", "Landroidx/media3/exoplayer/drm/u;", "provisioningDelegate$delegate", "Lai/k;", "getProvisioningDelegate", "()Landroidx/media3/exoplayer/drm/u;", "provisioningDelegate", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FPDIDrmSessionManagerProvider extends C9205d {
    private static final int MIN_LOADABLE_RETRY_COUNT = 1;
    private static final String TAG = "FPDISessionMgrProvider";
    private InterfaceC21233l<? super byte[], Unit> callback;
    private final PlayerPlaybackCertManager certManager;
    private final Context context;
    private C25744w mediaItem;

    /* JADX INFO: renamed from: provisioningDelegate$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k provisioningDelegate;

    public FPDIDrmSessionManagerProvider(Context context, PlayerPlaybackCertManager certManager, InterfaceC21233l<? super byte[], Unit> callback) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(certManager, "certManager");
        C19981l.m26525g(callback, "callback");
        this.context = context;
        this.certManager = certManager;
        this.callback = callback;
        this.provisioningDelegate = C8535l.m11031b(new C4776b(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C9222u getProvisioningDelegate() {
        return (C9222u) this.provisioningDelegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C9222u provisioningDelegate_delegate$lambda$0() {
        return new C9222u(null, false, new C1258p.a());
    }

    @Override // androidx.media3.exoplayer.drm.C9205d
    public InterfaceC9212k createManager(C25744w.e drmConfiguration) {
        C19981l.m26525g(drmConfiguration, "drmConfiguration");
        drmConfiguration.m32165b().toString();
        InterfaceC9225x interfaceC9225x = new InterfaceC9225x() { // from class: com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider$createManager$mediaDrmCallback$1
            @Override // androidx.media3.exoplayer.drm.InterfaceC9225x
            public InterfaceC9225x.a executeCertRequest(UUID uuid) {
                C19981l.m26525g(uuid, "uuid");
                PlayerPlaybackCertManager playerPlaybackCertManager = this.this$0.certManager;
                C25744w c25744w = this.this$0.mediaItem;
                if (c25744w == null) {
                    C19981l.m26531m("mediaItem");
                    throw null;
                }
                byte[] bArrFetchCertificate = playerPlaybackCertManager.fetchCertificate(c25744w, PlayerPlaybackCertManager.CertType.Widevine);
                int length = bArrFetchCertificate.length;
                return new InterfaceC9225x.a(bArrFetchCertificate);
            }

            public InterfaceC9225x.a executeKeyRequest(UUID uuid, InterfaceC9217p.a request) {
                C19981l.m26525g(uuid, "uuid");
                C19981l.m26525g(request, "request");
                InterfaceC9225x.a.C26100a c26100a = new InterfaceC9225x.a.C26100a(C0519d0.f1718f);
                c26100a.f32449c = C9206e.f32390i;
                return new InterfaceC9225x.a(c26100a);
            }

            @Override // androidx.media3.exoplayer.drm.InterfaceC9225x
            public InterfaceC9225x.a executeLicenseKeyRequest(UUID uuid, InterfaceC9217p.a request) {
                C19981l.m26525g(uuid, "uuid");
                C19981l.m26525g(request, "request");
                byte[] bArr = request.f32426a;
                Base64.encodeToString(bArr, 2);
                InterfaceC21233l interfaceC21233l = this.this$0.callback;
                C19981l.m26524f(bArr, "getData(...)");
                interfaceC21233l.invoke(bArr);
                InterfaceC9225x.a.C26100a c26100a = new InterfaceC9225x.a.C26100a(C0519d0.f1718f);
                c26100a.f32449c = C9206e.f32390i;
                return new InterfaceC9225x.a(c26100a);
            }

            @Override // androidx.media3.exoplayer.drm.InterfaceC9225x
            public InterfaceC9225x.a executeProvisionRequest(UUID uuid, InterfaceC9217p.b request) {
                C19981l.m26525g(uuid, "uuid");
                C19981l.m26525g(request, "request");
                return this.this$0.getProvisioningDelegate().executeProvisionRequest(uuid, request);
            }
        };
        HashMap map = new HashMap();
        int i10 = C25732k.f88693a;
        C7034h c7034h = new C7034h(1);
        UUID uuid = drmConfiguration.f88982a;
        uuid.getClass();
        C9203b c9203b = new C9203b(uuid, interfaceC9225x, map, drmConfiguration.f88985d, new int[0], drmConfiguration.f88986e, c7034h);
        byte[] bArr = drmConfiguration.f88989h;
        byte[] bArrCopyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        C1255m.m2211y(c9203b.f32366m.isEmpty());
        c9203b.f32375v = bArrCopyOf;
        return c9203b;
    }

    @Override // androidx.media3.exoplayer.drm.C9205d, androidx.media3.exoplayer.drm.InterfaceC9213l
    public InterfaceC9212k get(C25744w mediaItem) {
        C19981l.m26525g(mediaItem, "mediaItem");
        this.mediaItem = mediaItem;
        InterfaceC9212k interfaceC9212k = super.get(mediaItem);
        C19981l.m26524f(interfaceC9212k, "get(...)");
        return interfaceC9212k;
    }
}
