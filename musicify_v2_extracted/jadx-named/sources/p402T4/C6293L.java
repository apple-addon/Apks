package p402T4;

import ai.C8541r;
import androidx.paging.AbstractC9345x;
import androidx.paging.C9280B;
import androidx.paging.C9286H;
import androidx.paging.C9294N;
import androidx.paging.C9330m;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p355Qj.C4868i;
import p355Qj.C4881o0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p537Zj.C8348c;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: T4.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1", m24904f = "PageFetcherSnapshot.kt", m24905l = {C13449BR.isInitialized, 98}, m24906m = "invokeSuspend")
public final class C6293L extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super C6355y>, Integer, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21126a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC4866h f21127b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f21128c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9286H f21129d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ EnumC6285D f21130e;

    /* JADX INFO: renamed from: f */
    public C8348c f21131f;

    /* JADX INFO: renamed from: g */
    public int f21132g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6293L(Continuation continuation, C9286H c9286h, EnumC6285D enumC6285D) {
        super(3, continuation);
        this.f21129d = c9286h;
        this.f21130e = enumC6285D;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4866h<? super C6355y> interfaceC4866h, Integer num, Continuation<? super Unit> continuation) {
        C6293L c6293l = new C6293L(continuation, this.f21129d, this.f21130e);
        c6293l.f21127b = interfaceC4866h;
        c6293l.f21128c = num;
        return c6293l.invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c0, code lost:
    
        if (com.apple.android.music.library3.C12947Q0.m16687q(r8, r2, r11) == r3) goto L36;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4866h interfaceC4866h;
        int iIntValue;
        C9294N.a aVar;
        C8348c c8348c;
        C4881o0 c4881o0;
        InterfaceC4864g c6296o;
        EnumC6285D loadType = this.f21130e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21126a;
        C9286H c9286h = this.f21129d;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    iIntValue = this.f21132g;
                    c8348c = this.f21131f;
                    aVar = (C9294N.a) this.f21128c;
                    interfaceC4866h = this.f21127b;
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
            interfaceC4866h = this.f21127b;
            iIntValue = ((Number) this.f21128c).intValue();
            aVar = c9286h.f33016h;
            c8348c = aVar.f33088a;
            this.f21127b = interfaceC4866h;
            this.f21128c = aVar;
            this.f21131f = c8348c;
            this.f21132g = iIntValue;
            this.f21126a = 1;
            if (c8348c.mo10873a(this) != enumC18475a) {
            }
            return enumC18475a;
            C9280B c9280b = aVar.f33089b.f33087l;
            if (C19981l.m26521c(c9280b.m13120a(loadType), AbstractC9345x.c.f33376b)) {
                c6296o = new C4868i(new C6355y[0]);
                c8348c.mo10874b(null);
            } else {
                if (!(c9280b.m13120a(loadType) instanceof AbstractC9345x.a)) {
                    c9280b.m13121b(loadType, AbstractC9345x.c.f33377c);
                }
                Unit unit = Unit.f64582a;
                c8348c.mo10874b(null);
                C9330m c9330m = c9286h.f33013e;
                c9330m.getClass();
                C19981l.m26525g(loadType, "loadType");
                int i11 = C9330m.c.f33319a[loadType.ordinal()];
                C9330m.b bVar = c9330m.f33312a;
                if (i11 == 1) {
                    c4881o0 = bVar.f33315a.f33314b;
                } else {
                    if (i11 != 2) {
                        throw new IllegalArgumentException("invalid load type for hints");
                    }
                    c4881o0 = bVar.f33316b.f33314b;
                }
                c6296o = new C6296O(C12947Q0.m16686p(c4881o0, iIntValue == 0 ? 0 : 1), iIntValue);
            }
            this.f21127b = null;
            this.f21128c = null;
            this.f21131f = null;
            this.f21126a = 2;
        } catch (Throwable th2) {
            c8348c.mo10874b(null);
            throw th2;
        }
    }
}
