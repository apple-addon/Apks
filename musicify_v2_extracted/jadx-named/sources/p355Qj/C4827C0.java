package p355Qj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p376Rj.C5508w;
import p402T4.C6315e;

/* JADX INFO: renamed from: Qj.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4827C0<T> implements InterfaceC4866h<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4866h<T> f16140a;

    /* JADX INFO: renamed from: b */
    public final C6315e f16141b;

    public C4827C0(InterfaceC4866h interfaceC4866h, C6315e c6315e) {
        this.f16140a = interfaceC4866h;
        this.f16141b = c6315e;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        if (((p355Qj.C4827C0) r7).m7096c(r0) == r1) goto L29;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m7096c(AbstractC18775c abstractC18775c) throws Throwable {
        C4825B0 c4825b0;
        Throwable th2;
        C5508w c5508w;
        C4827C0<T> c4827c0;
        InterfaceC4866h<T> interfaceC4866h;
        if (abstractC18775c instanceof C4825B0) {
            c4825b0 = (C4825B0) abstractC18775c;
            int i10 = c4825b0.f16130e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4825b0.f16130e = i10 - Integer.MIN_VALUE;
            } else {
                c4825b0 = new C4825B0(this, abstractC18775c);
            }
        } else {
            c4825b0 = new C4825B0(this, abstractC18775c);
        }
        Object obj = c4825b0.f16128c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4825b0.f16130e;
        if (i11 != 0) {
            if (i11 == 1) {
                c5508w = c4825b0.f16127b;
                c4827c0 = c4825b0.f16126a;
                try {
                    C8541r.m11034b(obj);
                    c5508w.releaseIntercepted();
                    interfaceC4866h = c4827c0.f16140a;
                    if (interfaceC4866h instanceof C4827C0) {
                        return Unit.f64582a;
                    }
                    c4825b0.f16126a = null;
                    c4825b0.f16127b = null;
                    c4825b0.f16130e = 2;
                } catch (Throwable th3) {
                    th2 = th3;
                    c5508w.releaseIntercepted();
                    throw th2;
                }
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        C5508w c5508w2 = new C5508w(this.f16140a, c4825b0.getContext());
        try {
            C6315e c6315e = this.f16141b;
            c4825b0.f16126a = this;
            c4825b0.f16127b = c5508w2;
            c4825b0.f16130e = 1;
            if (c6315e.invoke(c5508w2, c4825b0) != enumC18475a) {
                c4827c0 = this;
                c5508w = c5508w2;
                c5508w.releaseIntercepted();
                interfaceC4866h = c4827c0.f16140a;
                if (interfaceC4866h instanceof C4827C0) {
                    return Unit.f64582a;
                }
                c4825b0.f16126a = null;
                c4825b0.f16127b = null;
                c4825b0.f16130e = 2;
            }
            return enumC18475a;
        } catch (Throwable th4) {
            th2 = th4;
            c5508w = c5508w2;
            c5508w.releaseIntercepted();
            throw th2;
        }
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        return this.f16140a.emit(t9, continuation);
    }
}
