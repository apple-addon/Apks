package p541a2;

import java.util.HashMap;
import p519Z1.C8045d;
import p519Z1.C8047f;

/* JADX INFO: renamed from: a2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8381d extends C8045d {

    /* JADX INFO: renamed from: n0 */
    public float f29094n0;

    /* JADX INFO: renamed from: o0 */
    @Deprecated
    public final HashMap<String, Float> f29095o0;

    /* JADX INFO: renamed from: p0 */
    @Deprecated
    public final HashMap<String, Float> f29096p0;

    /* JADX INFO: renamed from: q0 */
    @Deprecated
    public final HashMap<String, Float> f29097q0;

    /* JADX INFO: renamed from: r0 */
    public HashMap<String, Float> f29098r0;

    /* JADX INFO: renamed from: s0 */
    public HashMap<String, Float> f29099s0;

    /* JADX INFO: renamed from: t0 */
    public C8047f.a f29100t0;

    public C8381d(C8047f c8047f, C8047f.d dVar) {
        super(c8047f, dVar);
        this.f29094n0 = 0.5f;
        this.f29095o0 = new HashMap<>();
        this.f29096p0 = new HashMap<>();
        this.f29097q0 = new HashMap<>();
        this.f29100t0 = C8047f.a.SPREAD;
    }

    /* JADX INFO: renamed from: t */
    public final float m10896t(String str) {
        HashMap<String, Float> map = this.f29099s0;
        if (map == null || !map.containsKey(str)) {
            return 0.0f;
        }
        return this.f29099s0.get(str).floatValue();
    }

    /* JADX INFO: renamed from: u */
    public final float m10897u(String str) {
        HashMap<String, Float> map = this.f29097q0;
        if (map.containsKey(str)) {
            return map.get(str).floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: v */
    public final float m10898v(String str) {
        HashMap<String, Float> map = this.f29098r0;
        if (map == null || !map.containsKey(str)) {
            return 0.0f;
        }
        return this.f29098r0.get(str).floatValue();
    }

    /* JADX INFO: renamed from: w */
    public final float m10899w(String str) {
        HashMap<String, Float> map = this.f29096p0;
        if (map.containsKey(str)) {
            return map.get(str).floatValue();
        }
        return 0.0f;
    }
}
