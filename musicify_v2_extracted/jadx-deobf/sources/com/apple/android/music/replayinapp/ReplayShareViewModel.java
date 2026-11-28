package com.apple.android.music.replayinapp;

import ai.C8541r;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import bi.C10075n;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C11499E0;
import com.apple.android.music.common.coil.C11824b;
import com.apple.android.music.common.coil.EnumC11823a;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.internals.ShareAsset;
import com.apple.android.music.mediaapi.models.internals.ShareAssetResults;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p930wa.C24554A0;
import p930wa.C24646z0;
import p930wa.EnumC24597b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J[\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, m26487d2 = {"Lcom/apple/android/music/replayinapp/ReplayShareViewModel;", "Landroidx/lifecycle/b0;", "Lwa/A0;", "dataSource", "<init>", "(Lwa/A0;)V", "", "id", "Lcom/apple/android/music/replayinapp/a;", "assetKind", "", "year", "Lwa/b;", "colorTheme", "value", "Lkotlin/Function0;", "", "onError", "Lkotlin/Function1;", "Ljava/io/File;", "onFinished", "downloadShareAsset", "(Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILwa/b;Ljava/lang/String;Loi/a;Loi/l;)V", "assetFile", "sharePlatformId", "Landroid/app/Activity;", "activity", "shareAssetToPlatform", "(Ljava/io/File;Ljava/lang/String;Landroid/app/Activity;)V", "cancelDownloading", "()V", "Lwa/A0;", "LNj/r0;", "downloadAssetJob", "LNj/r0;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ReplayShareViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    public static final String FILE_NAME = "replay_share_asset.png";
    public static final int SHARE_ASSET_HEIGHT = 1920;
    public static final int SHARE_ASSET_WIDTH = 1080;
    private static final String TAG = "ReplayShareViewModel";
    private final C24554A0 dataSource;
    private InterfaceC4124r0 downloadAssetJob;

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayShareViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayShareViewModel$downloadShareAsset$1", m24904f = "ReplayShareViewModel.kt", m24905l = {64, 72}, m24906m = "invokeSuspend")
    public static final class C14506b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49847a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f49848b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EnumC14507a f49849c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f49850d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EnumC24597b f49851e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f49852f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ReplayShareViewModel f49853g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC21222a<Unit> f49854h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC21233l<File, Unit> f49855j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C14506b(String str, EnumC14507a enumC14507a, int i10, EnumC24597b enumC24597b, String str2, ReplayShareViewModel replayShareViewModel, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21233l<? super File, Unit> interfaceC21233l, Continuation<? super C14506b> continuation) {
            super(2, continuation);
            this.f49848b = str;
            this.f49849c = enumC14507a;
            this.f49850d = i10;
            this.f49851e = enumC24597b;
            this.f49852f = str2;
            this.f49853g = replayShareViewModel;
            this.f49854h = interfaceC21222a;
            this.f49855j = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14506b(this.f49848b, this.f49849c, this.f49850d, this.f49851e, this.f49852f, this.f49853g, this.f49854h, this.f49855j, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14506b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x00f4, code lost:
        
            if (r0 == r8) goto L42;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            String strValueOf;
            Object objM6224f;
            Error[] errors;
            Error error;
            Error[] errors2;
            Error error2;
            Error[] errors3;
            Object objM16012a;
            ShareAssetResults results;
            ShareAsset shareAsset;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49847a;
            InterfaceC21222a<Unit> interfaceC21222a = this.f49854h;
            Integer status = null;
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                    objM6224f = obj;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    objM16012a = obj;
                }
                File file = (File) objM16012a;
                if (file == null) {
                    interfaceC21222a.invoke();
                    return Unit.f64582a;
                }
                this.f49855j.invoke(file);
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            String str = ReplayShareViewModel.TAG;
            EnumC24597b enumC24597b = this.f49851e;
            String strM30664a = enumC24597b.m30664a();
            StringBuilder sb2 = new StringBuilder("share asset downloading: id ");
            String str2 = this.f49848b;
            sb2.append(str2);
            sb2.append(", assetKind ");
            EnumC14507a enumC14507a = this.f49849c;
            sb2.append(enumC14507a);
            sb2.append(", year ");
            int i11 = this.f49850d;
            sb2.append(i11);
            sb2.append(", colorTheme ");
            sb2.append(strM30664a);
            sb2.append(" value ");
            sb2.append(this.f49852f);
            Log.m20250d(str, sb2.toString());
            String strValueOf2 = String.valueOf(i11 == -1 ? -1 : (i11 - 2015) % 10);
            if (i11 >= 2015) {
                strValueOf = String.valueOf(i11 + (-1) != -1 ? (i11 - 2016) % 10 : -1);
            } else {
                strValueOf = null;
            }
            C24554A0 c24554a0 = this.f49853g.dataSource;
            String strM18811a = enumC14507a.m18811a();
            String strM30664a2 = enumC24597b.m30664a();
            this.f49847a = 1;
            c24554a0.getClass();
            C7858c c7858c = C4087Y.f13770a;
            objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C24646z0(str2, strM18811a, strValueOf2, strM30664a2, this.f49852f, strValueOf, null), this);
            if (objM6224f != enumC18475a) {
            }
            return enumC18475a;
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objM6224f;
            String url = (mediaApiResponse == null || (results = mediaApiResponse.getResults()) == null || (shareAsset = results.getShareAsset()) == null) ? null : shareAsset.getUrl();
            if (mediaApiResponse == null || (!((errors3 = mediaApiResponse.getErrors()) == null || errors3.length == 0) || url == null)) {
                String str3 = ReplayShareViewModel.TAG;
                String title = (mediaApiResponse == null || (errors2 = mediaApiResponse.getErrors()) == null || (error2 = (Error) C10075n.m14359S(errors2)) == null) ? null : error2.getTitle();
                if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null && (error = (Error) C10075n.m14359S(errors)) != null) {
                    status = error.getStatus();
                }
                Log.m20252e(str3, "Error on getting asset url: " + title + ", " + status);
                interfaceC21222a.invoke();
                return Unit.f64582a;
            }
            C11824b c11824b = C11824b.f42556a;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
            this.f49847a = 2;
            objM16012a = c11824b.m16012a(contextM15193a, url, ReplayShareViewModel.SHARE_ASSET_WIDTH, ReplayShareViewModel.SHARE_ASSET_HEIGHT, EnumC11823a.PNG, ReplayShareViewModel.FILE_NAME, this);
        }
    }

    public ReplayShareViewModel() {
        this(null, 1, null);
    }

    public static /* synthetic */ void downloadShareAsset$default(ReplayShareViewModel replayShareViewModel, String str, EnumC14507a enumC14507a, int i10, EnumC24597b enumC24597b, String str2, InterfaceC21222a interfaceC21222a, InterfaceC21233l interfaceC21233l, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        replayShareViewModel.downloadShareAsset(str, enumC14507a, i10, enumC24597b, str2, interfaceC21222a, interfaceC21233l);
    }

    public final void cancelDownloading() {
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4124r0 interfaceC4124r1 = this.downloadAssetJob;
        if (interfaceC4124r1 == null || interfaceC4124r1.mo6133e0() || (interfaceC4124r0 = this.downloadAssetJob) == null) {
            return;
        }
        interfaceC4124r0.mo6132a(null);
    }

    public final void downloadShareAsset(String id2, EnumC14507a assetKind, int year, EnumC24597b colorTheme, String value, InterfaceC21222a<Unit> onError, InterfaceC21233l<? super File, Unit> onFinished) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(assetKind, "assetKind");
        C19981l.m26525g(colorTheme, "colorTheme");
        C19981l.m26525g(onError, "onError");
        C19981l.m26525g(onFinished, "onFinished");
        this.downloadAssetJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14506b(id2, assetKind, year, colorTheme, value, this, onError, onFinished, null), 3);
    }

    public final void shareAssetToPlatform(File assetFile, String sharePlatformId, Activity activity) {
        C19981l.m26525g(assetFile, "assetFile");
        C19981l.m26525g(sharePlatformId, "sharePlatformId");
        C19981l.m26525g(activity, "activity");
        try {
            Intent intentM15770a = C11499E0.m15770a(C11499E0.f41622a, sharePlatformId, activity, assetFile);
            if ((intentM15770a != null ? intentM15770a.resolveActivity(activity.getPackageManager()) : null) != null) {
                activity.startActivityForResult(intentM15770a, 0);
            }
        } catch (ActivityNotFoundException e10) {
            Log.m20253e(TAG, "shareAssetToPlatform fails: ", e10);
        }
    }

    public ReplayShareViewModel(C24554A0 c24554a0, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? new C24554A0() : c24554a0);
    }

    public ReplayShareViewModel(C24554A0 dataSource) {
        C19981l.m26525g(dataSource, "dataSource");
        this.dataSource = dataSource;
    }
}
