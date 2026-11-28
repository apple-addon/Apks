package androidx.paging;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.C4900y;
import p402T4.C6301U;
import p402T4.EnumC6285D;
import p537Zj.C8348c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.paging.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$2", m24904f = "PageFetcherSnapshot.kt", m24905l = {646, C13449BR.isItemSelected}, m24906m = "invokeSuspend")
public final class C9290L extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C9294N.a f33060a;

    /* JADX INFO: renamed from: b */
    public C8348c f33061b;

    /* JADX INFO: renamed from: c */
    public C9286H f33062c;

    /* JADX INFO: renamed from: d */
    public int f33063d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9286H<Object, Object> f33064e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9290L(C9286H<Object, Object> c9286h, Continuation<? super C9290L> continuation) {
        super(2, continuation);
        this.f33064e = c9286h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9290L(this.f33064e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9290L) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        if (androidx.paging.C9286H.m13128a(r1, r4, r3, r7) == r0) goto L18;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C9286H<Object, Object> c9286h;
        C9294N.a<Object, Object> aVar;
        C8348c c8348c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f33063d;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    c9286h = this.f33062c;
                    c8348c = this.f33061b;
                    aVar = this.f33060a;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            c9286h = this.f33064e;
            aVar = c9286h.f33016h;
            C8348c c8348c2 = aVar.f33088a;
            this.f33060a = aVar;
            this.f33061b = c8348c2;
            this.f33062c = c9286h;
            this.f33063d = 1;
            if (c8348c2.mo10873a(this) != enumC18475a) {
                c8348c = c8348c2;
            }
            return enumC18475a;
            C9294N<Object, Object> c9294n = aVar.f33089b;
            C4900y c4900y = new C4900y(C12947Q0.m16683m(c9294n.f33084i), new C6301U(c9294n, null));
            c8348c.mo10874b(null);
            EnumC6285D enumC6285D = EnumC6285D.PREPEND;
            this.f33060a = null;
            this.f33061b = null;
            this.f33062c = null;
            this.f33063d = 2;
        } catch (Throwable th2) {
            c8348c.mo10874b(null);
            throw th2;
        }
    }
}
