package hk;

import kotlin.Unit;
import p042bi.C3148l;

/* JADX INFO: renamed from: hk.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C5029k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3148l<char[]> f59355a = new C3148l<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59356b;

    public final void a(char[] array) {
        kotlin.jvm.internal.l.g(array, "array");
        synchronized (this) {
            try {
                int i10 = this.f59356b;
                if (array.length + i10 < C5025g.f59350a) {
                    this.f59356b = i10 + array.length;
                    this.f59355a.addLast(array);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final char[] b(int i10) {
        char[] cArr;
        synchronized (this) {
            C3148l<char[]> c3148l = this.f59355a;
            cArr = null;
            char[] cArrRemoveLast = c3148l.isEmpty() ? null : c3148l.removeLast();
            if (cArrRemoveLast != null) {
                this.f59356b -= cArrRemoveLast.length;
                cArr = cArrRemoveLast;
            }
        }
        return cArr == null ? new char[i10] : cArr;
    }
}
