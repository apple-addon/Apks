package com.apple.android.music.room.viewmodel;

import M6.d;
import N5.U;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.K;
import Nj.Y;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.k;
import p020ai.r;
import p108ei.a;
import p108ei.e;
import p150gi.i;
import p308oi.p;
import p515z9.j;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b0\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R/\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b0\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;", "Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "", "pid", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/app/Application;JLandroid/os/Bundle;)V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getLiveResult", "()Landroidx/lifecycle/H;", "load", "J", "getPid", "()J", "Landroid/os/Bundle;", "getArgs", "()Landroid/os/Bundle;", "Landroidx/lifecycle/MutableLiveData;", "mSeeAllResult$delegate", "Lai/k;", "getMSeeAllResult", "()Landroidx/lifecycle/MutableLiveData;", "mSeeAllResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PidRoomViewModel extends IdRoomViewModel {
    public static final int $stable = 8;
    private static final String TAG = "PidRoomViewModel";
    private final Bundle args;

    /* JADX INFO: renamed from: mSeeAllResult$delegate, reason: from kotlin metadata */
    private final k mSeeAllResult;
    private final long pid;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PidRoomViewModel f48656a;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(PidRoomViewModel pidRoomViewModel) {
            D.a aVar = D.a.f13561a;
            this.f48656a = pidRoomViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(e eVar, Throwable th2) {
            String unused = PidRoomViewModel.TAG;
            PidRoomViewModel pidRoomViewModel = this.f48656a;
            pidRoomViewModel.getPid();
            pidRoomViewModel.getMSeeAllResult().postValue(new T0(U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.room.viewmodel.PidRoomViewModel$load$2", f = "PidRoomViewModel.kt", l = {69}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48657a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PidRoomViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            l lVar;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48657a;
            PidRoomViewModel pidRoomViewModel = PidRoomViewModel.this;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    Bundle args = pidRoomViewModel.getArgs();
                    String string = args != null ? args.getString("profileViewRelationShipKey") : null;
                    if (kotlin.jvm.internal.l.c(string, "collaborators")) {
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        pidRoomViewModel.setPageTitle(AppleMusicApplication.a.c().getString(R.string.collaborators_see_all_title));
                        d dVar = new d(MediaLibrary.e.EntityTypeContainer, d.b.ID_TYPE_PID, pidRoomViewModel.getPid());
                        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                        if (mediaLibraryD0 == null) {
                            return Unit.f62964a;
                        }
                        m<l> mVarM0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).m0(dVar, false);
                        this.f48657a = 1;
                        obj = j.b(mVarM0, this);
                        if (obj == aVar) {
                            return aVar;
                        }
                    } else {
                        K.c(Log.e(PidRoomViewModel.TAG, "DEV ERROR! to implement load room from ML for relationship " + string));
                    }
                    return Unit.f62964a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                MediaApiResponse mediaApiResponseP = C9.G.p(lVar, false, null, 6);
                MediaEntity[] data = mediaApiResponseP != null ? mediaApiResponseP.getData() : null;
                lVar.release();
                pidRoomViewModel.getMSeeAllResult().postValue(new T0(U0.SUCCESS, data, null));
                return Unit.f62964a;
            } catch (Throwable th2) {
                lVar.release();
                throw th2;
            }
            kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
            lVar = (l) obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PidRoomViewModel(Application application, long j10, Bundle bundle) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.pid = j10;
        this.args = bundle;
        this.mSeeAllResult = p020ai.l.b(new U(7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<T0<MediaEntity[]>> getMSeeAllResult() {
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
    public H<T0<MediaEntity[]>> getLiveResult() {
        return getMSeeAllResult();
    }

    public final long getPid() {
        return this.pid;
    }

    @Override // com.apple.android.music.room.viewmodel.IdRoomViewModel, com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public H<T0<MediaEntity[]>> load() {
        b bVar = new b(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(bVar), null, new c(null), 2);
        return getMSeeAllResult();
    }

    public /* synthetic */ PidRoomViewModel(Application application, long j10, Bundle bundle, int i10, C5263g c5263g) {
        this(application, j10, (i10 & 4) != 0 ? null : bundle);
    }
}
