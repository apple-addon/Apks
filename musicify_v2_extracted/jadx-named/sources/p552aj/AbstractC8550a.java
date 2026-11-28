package p552aj;

import bi.AbstractC10064c;
import bi.C10074m;
import bi.C10075n;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.playback.model.PlaybackSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p195J3.C2533x;

/* JADX INFO: renamed from: aj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC8550a {

    /* JADX INFO: renamed from: a */
    public final int[] f29545a;

    /* JADX INFO: renamed from: b */
    public final int f29546b;

    /* JADX INFO: renamed from: c */
    public final int f29547c;

    /* JADX INFO: renamed from: d */
    public final int f29548d;

    /* JADX INFO: renamed from: e */
    public final List<Integer> f29549e;

    public AbstractC8550a(int... numbers) {
        List<Integer> listM14426M0;
        C19981l.m26525g(numbers, "numbers");
        this.f29545a = numbers;
        Integer numM14362V = C10075n.m14362V(0, numbers);
        this.f29546b = numM14362V != null ? numM14362V.intValue() : -1;
        Integer numM14362V2 = C10075n.m14362V(1, numbers);
        this.f29547c = numM14362V2 != null ? numM14362V2.intValue() : -1;
        Integer numM14362V3 = C10075n.m14362V(2, numbers);
        this.f29548d = numM14362V3 != null ? numM14362V3.intValue() : -1;
        if (numbers.length <= 3) {
            listM14426M0 = C10085x.f36819a;
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException(C2533x.m4043d(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), numbers.length, '.'));
            }
            listM14426M0 = C10083v.m14426M0(new AbstractC10064c.d(new C10074m(numbers), 3, numbers.length));
        }
        this.f29549e = listM14426M0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11035a(int i10, int i11, int i12) {
        int i13 = this.f29546b;
        if (i13 > i10) {
            return true;
        }
        if (i13 < i10) {
            return false;
        }
        int i14 = this.f29547c;
        if (i14 > i11) {
            return true;
        }
        return i14 >= i11 && this.f29548d >= i12;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        AbstractC8550a abstractC8550a = (AbstractC8550a) obj;
        return this.f29546b == abstractC8550a.f29546b && this.f29547c == abstractC8550a.f29547c && this.f29548d == abstractC8550a.f29548d && C19981l.m26521c(this.f29549e, abstractC8550a.f29549e);
    }

    public final int hashCode() {
        int i10 = this.f29546b;
        int i11 = (i10 * 31) + this.f29547c + i10;
        int i12 = (i11 * 31) + this.f29548d + i11;
        return this.f29549e.hashCode() + (i12 * 31) + i12;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i10 : this.f29545a) {
            if (i10 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList.isEmpty() ? PlaybackSource.UNKNOWN : C10083v.m14454j0(arrayList, ".", null, null, null, 62);
    }
}
