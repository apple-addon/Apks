package fk;

import com.apple.android.music.collection2.fragment.C3350b;
import java.lang.Enum;
import java.util.Arrays;

/* JADX INFO: renamed from: fk.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4981y<T extends Enum<T>> implements p044bk.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f58375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C4980x f58376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p020ai.t f58377c;

    public C4981y(String str, T[] values) {
        kotlin.jvm.internal.l.g(values, "values");
        this.f58375a = values;
        this.f58377c = p020ai.l.b(new C3350b(this, 1, str));
    }

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        int iO = decoder.O(getDescriptor());
        T[] tArr = this.f58375a;
        if (iO >= 0 && iO < tArr.length) {
            return tArr[iO];
        }
        throw new p044bk.i(iO + " is not among valid " + getDescriptor().h() + " enum values, values size is " + tArr.length);
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return (p088dk.e) this.f58377c.getValue();
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        Enum value = (Enum) obj;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        T[] tArr = this.f58375a;
        int iY = p042bi.n.Y(tArr, value);
        if (iY != -1) {
            encoder.G(getDescriptor(), iY);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(value);
        sb2.append(" is not a valid enum ");
        sb2.append(getDescriptor().h());
        sb2.append(", must be one of ");
        String string = Arrays.toString(tArr);
        kotlin.jvm.internal.l.f(string, "toString(...)");
        sb2.append(string);
        throw new p044bk.i(sb2.toString());
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().h() + '>';
    }
}
