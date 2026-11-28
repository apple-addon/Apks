package p437V;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: V.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6909J {

    /* JADX INFO: renamed from: a */
    public final int f23325a;

    /* JADX INFO: renamed from: b */
    public final C6908I[] f23326b;

    /* JADX INFO: renamed from: c */
    public final C6915P f23327c;

    /* JADX INFO: renamed from: d */
    public final Object f23328d;

    /* JADX INFO: renamed from: e */
    public final int f23329e;

    /* JADX INFO: renamed from: f */
    public final int f23330f;

    /* JADX INFO: renamed from: g */
    public final int f23331g;

    public C6909J(int i10, C6908I[] c6908iArr, C6915P c6915p, List list, int i11) {
        this.f23325a = i10;
        this.f23326b = c6908iArr;
        this.f23327c = c6915p;
        this.f23328d = list;
        this.f23329e = i11;
        int iMax = 0;
        for (C6908I c6908i : c6908iArr) {
            iMax = Math.max(iMax, c6908i.f23315o);
        }
        this.f23330f = iMax;
        int i12 = iMax + this.f23329e;
        this.f23331g = i12 >= 0 ? i12 : 0;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: a */
    public final C6908I[] m9298a(int i10, int i11, int i12) {
        C6908I[] c6908iArr = this.f23326b;
        int length = c6908iArr.length;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < length) {
            C6908I c6908i = c6908iArr[i13];
            int i16 = i14 + 1;
            int i17 = (int) ((C6929c) this.f23328d.get(i14)).f23412a;
            int i18 = i10;
            c6908i.m9297q(i18, ((int[]) this.f23327c.f23346b)[i15], i11, i12, this.f23325a, i15);
            Unit unit = Unit.f64582a;
            i15 += i17;
            i13++;
            i10 = i18;
            i14 = i16;
        }
        return c6908iArr;
    }
}
