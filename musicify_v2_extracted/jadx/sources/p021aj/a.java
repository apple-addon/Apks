package p021aj;

import J3.C1366x;
import com.apple.android.music.playback.model.PlaybackSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.AbstractC3139c;
import p042bi.C3149m;
import p042bi.n;
import p042bi.v;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f29131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<Integer> f29135e;

    public a(int... numbers) {
        List<Integer> listM0;
        l.g(numbers, "numbers");
        this.f29131a = numbers;
        Integer numV = n.V(0, numbers);
        this.f29132b = numV != null ? numV.intValue() : -1;
        Integer numV2 = n.V(1, numbers);
        this.f29133c = numV2 != null ? numV2.intValue() : -1;
        Integer numV3 = n.V(2, numbers);
        this.f29134d = numV3 != null ? numV3.intValue() : -1;
        if (numbers.length <= 3) {
            listM0 = x.f36258a;
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException(C1366x.d(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), numbers.length, '.'));
            }
            listM0 = v.M0(new AbstractC3139c.d(new C3149m(numbers), 3, numbers.length));
        }
        this.f29135e = listM0;
    }

    public final boolean a(int i10, int i11, int i12) {
        int i13 = this.f29132b;
        if (i13 > i10) {
            return true;
        }
        if (i13 < i10) {
            return false;
        }
        int i14 = this.f29133c;
        if (i14 > i11) {
            return true;
        }
        return i14 >= i11 && this.f29134d >= i12;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        a aVar = (a) obj;
        return this.f29132b == aVar.f29132b && this.f29133c == aVar.f29133c && this.f29134d == aVar.f29134d && l.c(this.f29135e, aVar.f29135e);
    }

    public final int hashCode() {
        int i10 = this.f29132b;
        int i11 = (i10 * 31) + this.f29133c + i10;
        int i12 = (i11 * 31) + this.f29134d + i11;
        return this.f29135e.hashCode() + (i12 * 31) + i12;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i10 : this.f29131a) {
            if (i10 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList.isEmpty() ? PlaybackSource.UNKNOWN : v.j0(arrayList, ".", null, null, null, 62);
    }
}
