package com.apple.android.music.songcredits;

import C9.E;
import F9.d;
import G5.h;
import Nj.C1699g;
import Nj.G;
import Sa.C2136j;
import android.os.Bundle;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.InterfaceC2824d;
import p020ai.k;
import p020ai.l;
import p020ai.r;
import p042bi.n;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R'\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\"\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010!R\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/apple/android/music/songcredits/SongCreditsViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Landroid/os/Bundle;", "arguments", "", "setArguments", "(Landroid/os/Bundle;)V", "loadSongCredits", "Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;", "epoxyController", "onSaveInstanceState", "(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;)V", "onRestoreInstanceState", "", ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, "Ljava/lang/String;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "_songCreditsLiveData$delegate", "Lai/k;", "get_songCreditsLiveData", "()Landroidx/lifecycle/MutableLiveData;", "_songCreditsLiveData", "Lw9/a;", "mediaApi$delegate", "getMediaApi", "()Lw9/a;", "mediaApi", "epoxyBundle$delegate", "getEpoxyBundle", "()Landroid/os/Bundle;", "epoxyBundle", "Landroidx/lifecycle/H;", "getSongCreditsLiveData", "()Landroidx/lifecycle/H;", "songCreditsLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SongCreditsViewModel extends b0 {
    public static final int $stable = 8;
    private static final String TAG = "SongCreditsViewModel";
    private String songId;

    /* JADX INFO: renamed from: _songCreditsLiveData$delegate, reason: from kotlin metadata */
    private final k _songCreditsLiveData = l.b(new C2136j(3));

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final k mediaApi = l.b(new h(6));

    /* JADX INFO: renamed from: epoxyBundle$delegate, reason: from kotlin metadata */
    private final k epoxyBundle = l.b(new M.b(4));

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.songcredits.SongCreditsViewModel$loadSongCredits$1$1", f = "SongCreditsViewModel.kt", l = {54, 55}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MediaApiResponse f50521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50522b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f50524d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f50524d = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SongCreditsViewModel.this.new b(this.f50524d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x005a  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaApiResponse mediaApiResponse;
            MediaEntity mediaEntity;
            MediaEntity[] data;
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.f50522b;
            SongCreditsViewModel songCreditsViewModel = SongCreditsViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC6589a mediaApi = songCreditsViewModel.getMediaApi();
                Map mapA = d.a("include", Relationship.CREDITS_RELATIONSHIP_KEY);
                this.f50522b = 1;
                obj = mediaApi.b0(this, "songs", this.f50524d, mapA);
                if (obj != aVar) {
                }
                return aVar;
            }
            if (i10 == 1) {
                r.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiResponse = this.f50521a;
                r.b(obj);
            }
            if (mediaApiResponse != null || (data = mediaApiResponse.getData()) == null) {
                mediaEntity = null;
            } else {
                mediaEntity = (MediaEntity) n.S(data);
            }
            songCreditsViewModel.get_songCreditsLiveData().postValue(new T0(U0.SUCCESS, mediaEntity, null));
            return Unit.f62964a;
            MediaApiResponse mediaApiResponse2 = (MediaApiResponse) obj;
            this.f50521a = mediaApiResponse2;
            this.f50522b = 2;
            if (E.e(mediaApiResponse2, this) != aVar) {
                mediaApiResponse = mediaApiResponse2;
                if (mediaApiResponse != null) {
                    mediaEntity = null;
                } else {
                    mediaEntity = null;
                }
                songCreditsViewModel.get_songCreditsLiveData().postValue(new T0(U0.SUCCESS, mediaEntity, null));
                return Unit.f62964a;
            }
            return aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData _songCreditsLiveData_delegate$lambda$0() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle epoxyBundle_delegate$lambda$2() {
        return new Bundle();
    }

    private final Bundle getEpoxyBundle() {
        return (Bundle) this.epoxyBundle.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC6589a getMediaApi() {
        return (InterfaceC6589a) this.mediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<T0<MediaEntity>> get_songCreditsLiveData() {
        return (MutableLiveData) this._songCreditsLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC6589a mediaApi_delegate$lambda$1() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    public final H<T0<MediaEntity>> getSongCreditsLiveData() {
        return get_songCreditsLiveData();
    }

    public final void loadSongCredits() {
        String str = this.songId;
        if (str != null) {
            C1699g.c(c0.a(this), null, null, new b(str, null), 3);
        }
    }

    public final void onRestoreInstanceState(SongCreditsEpoxyController epoxyController) {
        if (!getEpoxyBundle().containsKey("saved_state_view_holders") || epoxyController == null) {
            return;
        }
        epoxyController.onRestoreInstanceState(getEpoxyBundle());
    }

    public final void onSaveInstanceState(SongCreditsEpoxyController epoxyController) {
        if (epoxyController != null) {
            epoxyController.onSaveInstanceState(getEpoxyBundle());
        }
    }

    public final void setArguments(Bundle arguments) {
        kotlin.jvm.internal.l.g(arguments, "arguments");
        if (arguments.containsKey("item_id")) {
            this.songId = arguments.getString("item_id");
        } else {
            this.songId = arguments.getString("adamId");
        }
    }
}
