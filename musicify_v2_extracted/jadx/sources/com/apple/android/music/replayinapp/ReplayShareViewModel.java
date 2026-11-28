package com.apple.android.music.replayinapp;

import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.apple.android.music.common.E0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.Log;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p456wa.A0;
import p456wa.EnumC6668b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J[\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/apple/android/music/replayinapp/ReplayShareViewModel;", "Landroidx/lifecycle/b0;", "Lwa/A0;", "dataSource", "<init>", "(Lwa/A0;)V", "", "id", "Lcom/apple/android/music/replayinapp/a;", "assetKind", "", "year", "Lwa/b;", "colorTheme", "value", "Lkotlin/Function0;", "", "onError", "Lkotlin/Function1;", "Ljava/io/File;", "onFinished", "downloadShareAsset", "(Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILwa/b;Ljava/lang/String;Loi/a;Loi/l;)V", "assetFile", "sharePlatformId", "Landroid/app/Activity;", "activity", "shareAssetToPlatform", "(Ljava/io/File;Ljava/lang/String;Landroid/app/Activity;)V", "cancelDownloading", "()V", "Lwa/A0;", "LNj/r0;", "downloadAssetJob", "LNj/r0;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayShareViewModel extends b0 {
    public static final int $stable = 8;
    public static final String FILE_NAME = "replay_share_asset.png";
    public static final int SHARE_ASSET_HEIGHT = 1920;
    public static final int SHARE_ASSET_WIDTH = 1080;
    private static final String TAG = "ReplayShareViewModel";
    private final A0 dataSource;
    private InterfaceC1721r0 downloadAssetJob;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayShareViewModel$downloadShareAsset$1", f = "ReplayShareViewModel.kt", l = {64, 72}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f48490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ a f48491c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f48492d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ EnumC6668b f48493e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f48494f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ ReplayShareViewModel f48495g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f48496h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<File, Unit> f48497j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, a aVar, int i10, EnumC6668b enumC6668b, String str2, ReplayShareViewModel replayShareViewModel, p308oi.a<Unit> aVar2, p308oi.l<? super File, Unit> lVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f48490b = str;
            this.f48491c = aVar;
            this.f48492d = i10;
            this.f48493e = enumC6668b;
            this.f48494f = str2;
            this.f48495g = replayShareViewModel;
            this.f48496h = aVar2;
            this.f48497j = lVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f48490b, this.f48491c, this.f48492d, this.f48493e, this.f48494f, this.f48495g, this.f48496h, this.f48497j, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x00f4, code lost:
        
            if (r0 == r8) goto L42;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 342
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.replayinapp.ReplayShareViewModel.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ReplayShareViewModel() {
        this(null, 1, null);
    }

    public static /* synthetic */ void downloadShareAsset$default(ReplayShareViewModel replayShareViewModel, String str, a aVar, int i10, EnumC6668b enumC6668b, String str2, p308oi.a aVar2, p308oi.l lVar, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        replayShareViewModel.downloadShareAsset(str, aVar, i10, enumC6668b, str2, aVar2, lVar);
    }

    public final void cancelDownloading() {
        InterfaceC1721r0 interfaceC1721r0;
        InterfaceC1721r0 interfaceC1721r1 = this.downloadAssetJob;
        if (interfaceC1721r1 == null || interfaceC1721r1.e0() || (interfaceC1721r0 = this.downloadAssetJob) == null) {
            return;
        }
        interfaceC1721r0.a(null);
    }

    public final void downloadShareAsset(String id2, a assetKind, int year, EnumC6668b colorTheme, String value, p308oi.a<Unit> onError, p308oi.l<? super File, Unit> onFinished) {
        kotlin.jvm.internal.l.g(id2, "id");
        kotlin.jvm.internal.l.g(assetKind, "assetKind");
        kotlin.jvm.internal.l.g(colorTheme, "colorTheme");
        kotlin.jvm.internal.l.g(onError, "onError");
        kotlin.jvm.internal.l.g(onFinished, "onFinished");
        this.downloadAssetJob = C1699g.c(c0.a(this), null, null, new b(id2, assetKind, year, colorTheme, value, this, onError, onFinished, null), 3);
    }

    public final void shareAssetToPlatform(File assetFile, String sharePlatformId, Activity activity) {
        kotlin.jvm.internal.l.g(assetFile, "assetFile");
        kotlin.jvm.internal.l.g(sharePlatformId, "sharePlatformId");
        kotlin.jvm.internal.l.g(activity, "activity");
        try {
            Intent intentA = E0.a(E0.f40437a, sharePlatformId, activity, assetFile);
            if ((intentA != null ? intentA.resolveActivity(activity.getPackageManager()) : null) != null) {
                activity.startActivityForResult(intentA, 0);
            }
        } catch (ActivityNotFoundException e10) {
            Log.e(TAG, "shareAssetToPlatform fails: ", e10);
        }
    }

    public ReplayShareViewModel(A0 a10, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? new A0() : a10);
    }

    public ReplayShareViewModel(A0 dataSource) {
        kotlin.jvm.internal.l.g(dataSource, "dataSource");
        this.dataSource = dataSource;
    }
}
