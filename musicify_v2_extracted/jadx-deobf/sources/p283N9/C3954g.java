package p283N9;

import ai.C8541r;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.common.views.C12079G;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.C13606L0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p987z3.C25744w;

/* JADX INFO: renamed from: N9.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler$queueSongPaused$2", m24904f = "LyricsShareDeepLinkHandler.kt", m24905l = {C13449BR.hometown, C13449BR.horizontalPaddingOverride}, m24906m = "invokeSuspend")
public final class C3954g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public int f13511a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2806x f13512b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ CollectionItemView f13513c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f13514d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ActivityC9033t f13515e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3954g(C2806x c2806x, CollectionItemView collectionItemView, int i10, ActivityC9033t activityC9033t, Continuation<? super C3954g> continuation) {
        super(2, continuation);
        this.f13512b = c2806x;
        this.f13513c = collectionItemView;
        this.f13514d = i10;
        this.f13515e = activityC9033t;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3954g(this.f13512b, this.f13513c, this.f13514d, this.f13515e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
        return ((C3954g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        if (r9 == r0) goto L22;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f13511a;
        C2806x c2806x = this.f13512b;
        final CollectionItemView collectionItemView = this.f13513c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            final int i11 = this.f13514d;
            final ActivityC9033t activityC9033t = this.f13515e;
            InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: N9.f
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    C13606L0.m17244s(4, i11, activityC9033t, collectionItemView);
                    return Unit.f64582a;
                }
            };
            this.f13511a = 1;
            if (C12079G.m16146f(MediaSessionConstants.EVENT_QUEUE_ITEMS_ADDED, interfaceC21222a, this) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        str = (String) obj;
        if (!C19981l.m26521c(collectionItemView.getId(), str)) {
            return str;
        }
        C3955h c3955h = C3955h.f13516a;
        return null;
        C25744w c25744wMo4100c = c2806x.mo4100c();
        str = c25744wMo4100c != null ? c25744wMo4100c.f88925a : null;
        if (!C19981l.m26521c(collectionItemView.getId(), str)) {
            this.f13511a = 2;
            obj = C12079G.m16141a(c2806x, this);
        }
        if (!C19981l.m26521c(collectionItemView.getId(), str)) {
            return str;
        }
        C3955h c3955h2 = C3955h.f13516a;
        return null;
    }
}
