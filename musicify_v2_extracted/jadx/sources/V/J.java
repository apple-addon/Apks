package V;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I[] f23031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P f23032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f23033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f23036g;

    public J(int i10, I[] iArr, P p8, List list, int i11) {
        this.f23030a = i10;
        this.f23031b = iArr;
        this.f23032c = p8;
        this.f23033d = list;
        this.f23034e = i11;
        int iMax = 0;
        for (I i12 : iArr) {
            iMax = Math.max(iMax, i12.f23021o);
        }
        this.f23035f = iMax;
        int i13 = iMax + this.f23034e;
        this.f23036g = i13 >= 0 ? i13 : 0;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.List] */
    public final I[] a(int i10, int i11, int i12) {
        I[] iArr = this.f23031b;
        int length = iArr.length;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < length) {
            I i16 = iArr[i13];
            int i17 = i14 + 1;
            int i18 = (int) ((C2512c) this.f23033d.get(i14)).f23115a;
            int i19 = i10;
            i16.q(i19, ((int[]) this.f23032c.f23051b)[i15], i11, i12, this.f23030a, i15);
            Unit unit = Unit.f62964a;
            i15 += i18;
            i13++;
            i10 = i19;
            i14 = i17;
        }
        return iArr;
    }
}
