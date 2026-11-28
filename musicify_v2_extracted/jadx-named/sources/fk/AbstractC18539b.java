package fk;

import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p066D0.C0744n;
import p569bk.C10097i;
import p569bk.InterfaceC10090b;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10098j;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: fk.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18539b<T> implements InterfaceC10091c<T> {
    /* JADX INFO: renamed from: a */
    public InterfaceC10090b<T> mo14488a(InterfaceC18338a interfaceC18338a, String str) {
        return interfaceC18338a.mo24450a().mo24112R0(str, mo14487c());
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC10098j<T> mo14489b(InterfaceC18341d encoder, T value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        return encoder.mo24450a().mo24113S0(mo14487c(), value);
    }

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC23815d<T> mo14487c();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p569bk.InterfaceC10090b
    public final T deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e descriptor = getDescriptor();
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(descriptor);
        C19964F c19964f = new C19964F();
        T t9 = null;
        while (true) {
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(getDescriptor());
            if (iMo24451v0 == -1) {
                if (t9 != null) {
                    interfaceC18338aMo24117e.mo3436c(descriptor);
                    return t9;
                }
                throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) c19964f.f64587a)).toString());
            }
            if (iMo24451v0 == 0) {
                c19964f.f64587a = (T) interfaceC18338aMo24117e.mo1931M(getDescriptor(), iMo24451v0);
            } else {
                if (iMo24451v0 != 1) {
                    StringBuilder sb2 = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    String str = (String) c19964f.f64587a;
                    if (str == null) {
                        str = "unknown class";
                    }
                    sb2.append(str);
                    sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb2.append(iMo24451v0);
                    throw new C10097i(sb2.toString());
                }
                T t10 = c19964f.f64587a;
                if (t10 == 0) {
                    throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                }
                c19964f.f64587a = t10;
                t9 = (T) interfaceC18338aMo24117e.mo1946i0(getDescriptor(), iMo24451v0, C0744n.m1353d(this, interfaceC18338aMo24117e, (String) t10), null);
            }
        }
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, T value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC10098j<? super T> interfaceC10098jM1354e = C0744n.m1354e(this, encoder, value);
        InterfaceC18177e descriptor = getDescriptor();
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(descriptor);
        interfaceC18339bMo24118e.mo3460w0(getDescriptor(), 0, interfaceC10098jM1354e.getDescriptor().mo24201h());
        interfaceC18339bMo24118e.mo3458v(getDescriptor(), 1, interfaceC10098jM1354e, value);
        interfaceC18339bMo24118e.mo3436c(descriptor);
    }
}
