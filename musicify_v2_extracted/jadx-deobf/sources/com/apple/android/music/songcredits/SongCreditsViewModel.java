package com.apple.android.music.songcredits;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p053C9.C0582E;
import p118F9.C1358d;
import p135G5.C1552h;
import p252M.C3564b;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p388Sa.C5805j;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R'\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\"\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010!R\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006)"}, m26487d2 = {"Lcom/apple/android/music/songcredits/SongCreditsViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Landroid/os/Bundle;", "arguments", "", "setArguments", "(Landroid/os/Bundle;)V", "loadSongCredits", "Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;", "epoxyController", "onSaveInstanceState", "(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;)V", "onRestoreInstanceState", "", ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, "Ljava/lang/String;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "_songCreditsLiveData$delegate", "Lai/k;", "get_songCreditsLiveData", "()Landroidx/lifecycle/MutableLiveData;", "_songCreditsLiveData", "Lw9/a;", "mediaApi$delegate", "getMediaApi", "()Lw9/a;", "mediaApi", "epoxyBundle$delegate", "getEpoxyBundle", "()Landroid/os/Bundle;", "epoxyBundle", "Landroidx/lifecycle/H;", "getSongCreditsLiveData", "()Landroidx/lifecycle/H;", "songCreditsLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SongCreditsViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private static final String TAG = "SongCreditsViewModel";
    private String songId;

    /* JADX INFO: renamed from: _songCreditsLiveData$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k _songCreditsLiveData = C8535l.m11031b(new C5805j(3));

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mediaApi = C8535l.m11031b(new C1552h(6));

    /* JADX INFO: renamed from: epoxyBundle$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k epoxyBundle = C8535l.m11031b(new C3564b(4));

    /* JADX INFO: renamed from: com.apple.android.music.songcredits.SongCreditsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.songcredits.SongCreditsViewModel$loadSongCredits$1$1", m24904f = "SongCreditsViewModel.kt", m24905l = {54, 55}, m24906m = "invokeSuspend")
    public static final class C15307b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public MediaApiResponse f51892a;

        /* JADX INFO: renamed from: b */
        public int f51893b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f51895d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15307b(String str, Continuation<? super C15307b> continuation) {
            super(2, continuation);
            this.f51895d = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SongCreditsViewModel.this.new C15307b(this.f51895d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15307b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x005a  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaApiResponse mediaApiResponse;
            MediaEntity mediaEntity;
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51893b;
            SongCreditsViewModel songCreditsViewModel = SongCreditsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a mediaApi = songCreditsViewModel.getMediaApi();
                Map mapM2285a = C1358d.m2285a("include", Relationship.CREDITS_RELATIONSHIP_KEY);
                this.f51893b = 1;
                obj = mediaApi.mo30601b0(this, "songs", this.f51895d, mapM2285a);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiResponse = this.f51892a;
                C8541r.m11034b(obj);
            }
            if (mediaApiResponse != null || (data = mediaApiResponse.getData()) == null) {
                mediaEntity = null;
            } else {
                mediaEntity = (MediaEntity) C10075n.m14359S(data);
            }
            songCreditsViewModel.get_songCreditsLiveData().postValue(new C11590T0(EnumC11592U0.SUCCESS, mediaEntity, null));
            return Unit.f64582a;
            MediaApiResponse mediaApiResponse2 = (MediaApiResponse) obj;
            this.f51892a = mediaApiResponse2;
            this.f51893b = 2;
            if (C0582E.m1124e(mediaApiResponse2, this) != enumC18475a) {
                mediaApiResponse = mediaApiResponse2;
                if (mediaApiResponse != null) {
                    mediaEntity = null;
                } else {
                    mediaEntity = null;
                }
                songCreditsViewModel.get_songCreditsLiveData().postValue(new C11590T0(EnumC11592U0.SUCCESS, mediaEntity, null));
                return Unit.f64582a;
            }
            return enumC18475a;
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
    public final InterfaceC24474a getMediaApi() {
        return (InterfaceC24474a) this.mediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<C11590T0<MediaEntity>> get_songCreditsLiveData() {
        return (MutableLiveData) this._songCreditsLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC24474a mediaApi_delegate$lambda$1() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    public final AbstractC9138H<C11590T0<MediaEntity>> getSongCreditsLiveData() {
        return get_songCreditsLiveData();
    }

    public final void loadSongCredits() {
        String str = this.songId;
        if (str != null) {
            C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15307b(str, null), 3);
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
        C19981l.m26525g(arguments, "arguments");
        if (arguments.containsKey("item_id")) {
            this.songId = arguments.getString("item_id");
        } else {
            this.songId = arguments.getString("adamId");
        }
    }
}
