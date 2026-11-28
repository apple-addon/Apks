package p303O9;

import ai.C8541r;
import bi.C10086y;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p053C9.C0582E;
import p355Qj.InterfaceC4866h;
import p485X8.C7742r;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.newtab.NewTabRemoteDataSource$fetchNewTabGroupResponse$1", m24904f = "NewTabViewModel.kt", m24905l = {C13449BR.hiddenOnSocialProfile, C13449BR.hideDivider, C13449BR.hideEllipse}, m24906m = "invokeSuspend")
public final class C4413e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super MediaApiResponse>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public MediaApiResponse f15017a;

    /* JADX INFO: renamed from: b */
    public int f15018b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f15019c;

    public C4413e() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4413e c4413e = new C4413e(2, continuation);
        c4413e.f15019c = obj;
        return c4413e;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<? super MediaApiResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C4413e) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
    
        if (r3.emit(r1, r8) == r0) goto L22;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4866h interfaceC4866h;
        InterfaceC4866h interfaceC4866h2;
        MediaApiResponse mediaApiResponse;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f15018b;
        if (i10 != 0) {
            if (i10 == 1) {
                interfaceC4866h = (InterfaceC4866h) this.f15019c;
                C8541r.m11034b(obj);
            } else if (i10 == 2) {
                mediaApiResponse = this.f15017a;
                interfaceC4866h2 = (InterfaceC4866h) this.f15019c;
                C8541r.m11034b(obj);
                this.f15019c = null;
                this.f15017a = null;
                this.f15018b = 3;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        InterfaceC4866h interfaceC4866h3 = (InterfaceC4866h) this.f15019c;
        MediaApiQueryCmd.Builder builder = new MediaApiQueryCmd.Builder();
        builder.withGroup(MediaApiRepository.GroupType.EDITORIAL_GROUPING, "music");
        MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
        MediaApiQueryCmd mediaApiQueryCmdBuild = builder.build();
        HashMap mapM10230a = C7742r.m10230a(C10086y.f36820a);
        this.f15019c = interfaceC4866h3;
        this.f15018b = 1;
        Object groupResponse = companion.getGroupResponse(mediaApiQueryCmdBuild, mapM10230a, this);
        if (groupResponse != enumC18475a) {
            interfaceC4866h = interfaceC4866h3;
            obj = groupResponse;
        }
        return enumC18475a;
        MediaApiResponse mediaApiResponse2 = (MediaApiResponse) obj;
        this.f15019c = interfaceC4866h;
        this.f15017a = mediaApiResponse2;
        this.f15018b = 2;
        if (C0582E.m1124e(mediaApiResponse2, this) != enumC18475a) {
            interfaceC4866h2 = interfaceC4866h;
            mediaApiResponse = mediaApiResponse2;
            this.f15019c = null;
            this.f15017a = null;
            this.f15018b = 3;
        }
        return enumC18475a;
    }
}
