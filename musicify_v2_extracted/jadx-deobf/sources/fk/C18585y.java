package fk;

import ai.C8535l;
import ai.C8543t;
import bi.C10075n;
import com.apple.android.music.collection2.fragment.C11192b;
import dk.InterfaceC18177e;
import java.lang.Enum;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p569bk.C10097i;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18585y<T extends Enum<T>> implements InterfaceC10091c<T> {

    /* JADX INFO: renamed from: a */
    public final T[] f59926a;

    /* JADX INFO: renamed from: b */
    public C18583x f59927b;

    /* JADX INFO: renamed from: c */
    public final C8543t f59928c;

    public C18585y(String str, T[] values) {
        C19981l.m26525g(values, "values");
        this.f59926a = values;
        this.f59928c = C8535l.m11031b(new C11192b(this, 1, str));
    }

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        int iMo1932O = decoder.mo1932O(getDescriptor());
        T[] tArr = this.f59926a;
        if (iMo1932O >= 0 && iMo1932O < tArr.length) {
            return tArr[iMo1932O];
        }
        throw new C10097i(iMo1932O + " is not among valid " + getDescriptor().mo24201h() + " enum values, values size is " + tArr.length);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return (InterfaceC18177e) this.f59928c.getValue();
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        Enum value = (Enum) obj;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        T[] tArr = this.f59926a;
        int iM14365Y = C10075n.m14365Y(tArr, value);
        if (iM14365Y != -1) {
            encoder.mo3427G(getDescriptor(), iM14365Y);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(value);
        sb2.append(" is not a valid enum ");
        sb2.append(getDescriptor().mo24201h());
        sb2.append(", must be one of ");
        String string = Arrays.toString(tArr);
        C19981l.m26524f(string, "toString(...)");
        sb2.append(string);
        throw new C10097i(sb2.toString());
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().mo24201h() + '>';
    }
}
