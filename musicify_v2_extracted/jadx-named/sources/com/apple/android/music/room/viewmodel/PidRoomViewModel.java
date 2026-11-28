package com.apple.android.music.room.viewmodel;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p053C9.C0584G;
import p1000zh.AbstractC25927m;
import p259M6.C3651d;
import p279N5.C3865U;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p993z9.C25772j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b0\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R/\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b0\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, m26487d2 = {"Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;", "Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "", "pid", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/app/Application;JLandroid/os/Bundle;)V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getLiveResult", "()Landroidx/lifecycle/H;", "load", "J", "getPid", "()J", "Landroid/os/Bundle;", "getArgs", "()Landroid/os/Bundle;", "Landroidx/lifecycle/MutableLiveData;", "mSeeAllResult$delegate", "Lai/k;", "getMSeeAllResult", "()Landroidx/lifecycle/MutableLiveData;", "mSeeAllResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PidRoomViewModel extends IdRoomViewModel {
    public static final int $stable = 8;
    private static final String TAG = "PidRoomViewModel";
    private final Bundle args;

    /* JADX INFO: renamed from: mSeeAllResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mSeeAllResult;
    private final long pid;

    /* JADX INFO: renamed from: com.apple.android.music.room.viewmodel.PidRoomViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14594b extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ PidRoomViewModel f50017a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14594b(PidRoomViewModel pidRoomViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f50017a = pidRoomViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = PidRoomViewModel.TAG;
            PidRoomViewModel pidRoomViewModel = this.f50017a;
            pidRoomViewModel.getPid();
            pidRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.viewmodel.PidRoomViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.room.viewmodel.PidRoomViewModel$load$2", m24904f = "PidRoomViewModel.kt", m24905l = {69}, m24906m = "invokeSuspend")
    public static final class C14595c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50018a;

        public C14595c(Continuation<? super C14595c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PidRoomViewModel.this.new C14595c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14595c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            AbstractC10525l abstractC10525l;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50018a;
            PidRoomViewModel pidRoomViewModel = PidRoomViewModel.this;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    Bundle args = pidRoomViewModel.getArgs();
                    String string = args != null ? args.getString("profileViewRelationShipKey") : null;
                    if (C19981l.m26521c(string, "collaborators")) {
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        pidRoomViewModel.setPageTitle(AppleMusicApplication.C10541a.m15195c().getString(R.string.collaborators_see_all_title));
                        C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, pidRoomViewModel.getPid());
                        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                        if (mediaLibraryM15114d0 == null) {
                            return Unit.f64582a;
                        }
                        AbstractC25927m<AbstractC10525l> abstractC25927mM15131m0 = ((C10503a) mediaLibraryM15114d0).m15131m0(c3651d, false);
                        this.f50018a = 1;
                        obj = C25772j.m32194b(abstractC25927mM15131m0, this);
                        if (obj == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        C4060K.m6151c(Log.e(PidRoomViewModel.TAG, "DEV ERROR! to implement load room from ML for relationship " + string));
                    }
                    return Unit.f64582a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                MediaApiResponse mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l, false, null, 6);
                MediaEntity[] data = mediaApiResponseM1158p != null ? mediaApiResponseM1158p.getData() : null;
                abstractC10525l.release();
                pidRoomViewModel.getMSeeAllResult().postValue(new C11590T0(EnumC11592U0.SUCCESS, data, null));
                return Unit.f64582a;
            } catch (Throwable th2) {
                abstractC10525l.release();
                throw th2;
            }
            C19981l.m26524f(obj, "toSuspendable(...)");
            abstractC10525l = (AbstractC10525l) obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PidRoomViewModel(Application application, long j10, Bundle bundle) {
        super(application);
        C19981l.m26525g(application, "application");
        this.pid = j10;
        this.args = bundle;
        this.mSeeAllResult = C8535l.m11031b(new C3865U(7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<C11590T0<MediaEntity[]>> getMSeeAllResult() {
        return (MutableLiveData) this.mSeeAllResult.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mSeeAllResult_delegate$lambda$0() {
        return new MutableLiveData();
    }

    public final Bundle getArgs() {
        return this.args;
    }

    @Override // com.apple.android.music.room.viewmodel.IdRoomViewModel, com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public AbstractC9138H<C11590T0<MediaEntity[]>> getLiveResult() {
        return getMSeeAllResult();
    }

    public final long getPid() {
        return this.pid;
    }

    @Override // com.apple.android.music.room.viewmodel.IdRoomViewModel, com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public AbstractC9138H<C11590T0<MediaEntity[]>> load() {
        C14594b c14594b = new C14594b(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c14594b), null, new C14595c(null), 2);
        return getMSeeAllResult();
    }

    public /* synthetic */ PidRoomViewModel(Application application, long j10, Bundle bundle, int i10, C19976g c19976g) {
        this(application, j10, (i10 & 4) != 0 ? null : bundle);
    }
}
