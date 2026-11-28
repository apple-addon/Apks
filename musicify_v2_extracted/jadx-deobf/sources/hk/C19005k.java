package hk;

import bi.C10073l;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: hk.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C19005k {

    /* JADX INFO: renamed from: a */
    public final C10073l<char[]> f60917a = new C10073l<>();

    /* JADX INFO: renamed from: b */
    public int f60918b;

    /* JADX INFO: renamed from: a */
    public final void m25231a(char[] array) {
        C19981l.m26525g(array, "array");
        synchronized (this) {
            try {
                int i10 = this.f60918b;
                if (array.length + i10 < C19001g.f60912a) {
                    this.f60918b = i10 + array.length;
                    this.f60917a.addLast(array);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final char[] m25232b(int i10) {
        char[] cArr;
        synchronized (this) {
            C10073l<char[]> c10073l = this.f60917a;
            cArr = null;
            char[] cArrRemoveLast = c10073l.isEmpty() ? null : c10073l.removeLast();
            if (cArrRemoveLast != null) {
                this.f60918b -= cArrRemoveLast.length;
                cArr = cArrRemoveLast;
            }
        }
        return cArr == null ? new char[i10] : cArr;
    }
}
