package com.apple.android.music.playback.player.drm.fpdi;

import C3.d0;
import F3.m;
import F3.p;
import Qa.b;
import V3.h;
import android.content.Context;
import android.util.Base64;
import androidx.media3.exoplayer.drm.d;
import androidx.media3.exoplayer.drm.e;
import androidx.media3.exoplayer.drm.u;
import androidx.media3.exoplayer.drm.x;
import com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager;
import java.util.Arrays;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import p020ai.k;
import p308oi.l;
import p509z3.C7048k;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/apple/android/music/playback/player/drm/fpdi/FPDIDrmSessionManagerProvider;", "Landroidx/media3/exoplayer/drm/d;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "certManager", "Lkotlin/Function1;", "", "", "callback", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;Loi/l;)V", "Lz3/w;", "mediaItem", "Landroidx/media3/exoplayer/drm/k;", "get", "(Lz3/w;)Landroidx/media3/exoplayer/drm/k;", "Lz3/w$e;", "drmConfiguration", "createManager", "(Lz3/w$e;)Landroidx/media3/exoplayer/drm/k;", "Landroid/content/Context;", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "Loi/l;", "Lz3/w;", "Landroidx/media3/exoplayer/drm/u;", "provisioningDelegate$delegate", "Lai/k;", "getProvisioningDelegate", "()Landroidx/media3/exoplayer/drm/u;", "provisioningDelegate", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FPDIDrmSessionManagerProvider extends d {
    private static final int MIN_LOADABLE_RETRY_COUNT = 1;
    private static final String TAG = "FPDISessionMgrProvider";
    private l<? super byte[], Unit> callback;
    private final PlayerPlaybackCertManager certManager;
    private final Context context;
    private C7059w mediaItem;

    /* JADX INFO: renamed from: provisioningDelegate$delegate, reason: from kotlin metadata */
    private final k provisioningDelegate;

    public FPDIDrmSessionManagerProvider(Context context, PlayerPlaybackCertManager certManager, l<? super byte[], Unit> callback) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(certManager, "certManager");
        kotlin.jvm.internal.l.g(callback, "callback");
        this.context = context;
        this.certManager = certManager;
        this.callback = callback;
        this.provisioningDelegate = p020ai.l.b(new b(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u getProvisioningDelegate() {
        return (u) this.provisioningDelegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u provisioningDelegate_delegate$lambda$0() {
        return new u(null, false, new p.a());
    }

    @Override // androidx.media3.exoplayer.drm.d
    public androidx.media3.exoplayer.drm.k createManager(C7059w.e drmConfiguration) {
        kotlin.jvm.internal.l.g(drmConfiguration, "drmConfiguration");
        drmConfiguration.b().toString();
        x xVar = new x() { // from class: com.apple.android.music.playback.player.drm.fpdi.FPDIDrmSessionManagerProvider$createManager$mediaDrmCallback$1
            @Override // androidx.media3.exoplayer.drm.x
            public x.a executeCertRequest(UUID uuid) {
                kotlin.jvm.internal.l.g(uuid, "uuid");
                PlayerPlaybackCertManager playerPlaybackCertManager = this.this$0.certManager;
                C7059w c7059w = this.this$0.mediaItem;
                if (c7059w == null) {
                    kotlin.jvm.internal.l.m("mediaItem");
                    throw null;
                }
                byte[] bArrFetchCertificate = playerPlaybackCertManager.fetchCertificate(c7059w, PlayerPlaybackCertManager.CertType.Widevine);
                int length = bArrFetchCertificate.length;
                return new x.a(bArrFetchCertificate);
            }

            public x.a executeKeyRequest(UUID uuid, androidx.media3.exoplayer.drm.p.a request) {
                kotlin.jvm.internal.l.g(uuid, "uuid");
                kotlin.jvm.internal.l.g(request, "request");
                x.a.C0377a c0377a = new x.a.C0377a(d0.f1725f);
                c0377a.f31973c = e.f31914i;
                return new x.a(c0377a);
            }

            @Override // androidx.media3.exoplayer.drm.x
            public x.a executeLicenseKeyRequest(UUID uuid, androidx.media3.exoplayer.drm.p.a request) {
                kotlin.jvm.internal.l.g(uuid, "uuid");
                kotlin.jvm.internal.l.g(request, "request");
                byte[] bArr = request.f31950a;
                Base64.encodeToString(bArr, 2);
                l lVar = this.this$0.callback;
                kotlin.jvm.internal.l.f(bArr, "getData(...)");
                lVar.invoke(bArr);
                x.a.C0377a c0377a = new x.a.C0377a(d0.f1725f);
                c0377a.f31973c = e.f31914i;
                return new x.a(c0377a);
            }

            @Override // androidx.media3.exoplayer.drm.x
            public x.a executeProvisionRequest(UUID uuid, androidx.media3.exoplayer.drm.p.b request) {
                kotlin.jvm.internal.l.g(uuid, "uuid");
                kotlin.jvm.internal.l.g(request, "request");
                return this.this$0.getProvisioningDelegate().executeProvisionRequest(uuid, request);
            }
        };
        HashMap map = new HashMap();
        int i10 = C7048k.f86764a;
        h hVar = new h(1);
        UUID uuid = drmConfiguration.f87043a;
        uuid.getClass();
        androidx.media3.exoplayer.drm.b bVar = new androidx.media3.exoplayer.drm.b(uuid, xVar, map, drmConfiguration.f87046d, new int[0], drmConfiguration.f87047e, hVar);
        byte[] bArr = drmConfiguration.f87050h;
        byte[] bArrCopyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        m.y(bVar.f31891m.isEmpty());
        bVar.f31900v = bArrCopyOf;
        return bVar;
    }

    @Override // androidx.media3.exoplayer.drm.d, androidx.media3.exoplayer.drm.l
    public androidx.media3.exoplayer.drm.k get(C7059w mediaItem) {
        kotlin.jvm.internal.l.g(mediaItem, "mediaItem");
        this.mediaItem = mediaItem;
        androidx.media3.exoplayer.drm.k kVar = super.get(mediaItem);
        kotlin.jvm.internal.l.f(kVar, "get(...)");
        return kVar;
    }
}
