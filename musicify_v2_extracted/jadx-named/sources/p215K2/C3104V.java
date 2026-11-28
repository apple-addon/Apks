package p215K2;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.FileOutputStream;
import kotlin.Unit;
import p035Bd.C0354c;

/* JADX INFO: renamed from: K2.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3104V<T> extends C3096M<T> implements InterfaceC3144r0<T> {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p215K2.InterfaceC3144r0
    /* JADX INFO: renamed from: c */
    public final Object mo4907c(Object obj, AbstractC18775c abstractC18775c) {
        C3103U c3103u;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (abstractC18775c instanceof C3103U) {
            c3103u = (C3103U) abstractC18775c;
            int i10 = c3103u.f10080e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3103u.f10080e = i10 - Integer.MIN_VALUE;
            } else {
                c3103u = new C3103U(this, abstractC18775c);
            }
        } else {
            c3103u = new C3103U(this, abstractC18775c);
        }
        Object obj2 = c3103u.f10078c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3103u.f10080e;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            if (this.f10048c.get()) {
                throw new IllegalStateException("This scope has already been closed.");
            }
            FileOutputStream fileOutputStream3 = new FileOutputStream(this.f10046a);
            try {
                InterfaceC3116d0<T> interfaceC3116d0 = this.f10047b;
                C3138o0 c3138o0 = new C3138o0(fileOutputStream3);
                c3103u.f10076a = fileOutputStream3;
                c3103u.f10077b = fileOutputStream3;
                c3103u.f10080e = 1;
                if (interfaceC3116d0.mo4914a(obj, c3138o0) == enumC18475a) {
                    return enumC18475a;
                }
                fileOutputStream2 = fileOutputStream3;
                fileOutputStream = fileOutputStream2;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream3;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream2 = c3103u.f10077b;
            fileOutputStream = c3103u.f10076a;
            try {
                C8541r.m11034b(obj2);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    C0354c.m563g(fileOutputStream, th);
                    throw th4;
                }
            }
        }
        fileOutputStream2.getFD().sync();
        Unit unit = Unit.f64582a;
        C0354c.m563g(fileOutputStream, null);
        return Unit.f64582a;
    }
}
