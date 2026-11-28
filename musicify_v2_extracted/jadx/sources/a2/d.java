package a2;

import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends Z1.d {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public float f28686n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    @Deprecated
    public final HashMap<String, Float> f28687o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Deprecated
    public final HashMap<String, Float> f28688p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    @Deprecated
    public final HashMap<String, Float> f28689q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public HashMap<String, Float> f28690r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public HashMap<String, Float> f28691s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public Z1.f.a f28692t0;

    public d(Z1.f fVar, Z1.f.d dVar) {
        super(fVar, dVar);
        this.f28686n0 = 0.5f;
        this.f28687o0 = new HashMap<>();
        this.f28688p0 = new HashMap<>();
        this.f28689q0 = new HashMap<>();
        this.f28692t0 = Z1.f.a.SPREAD;
    }

    public final float t(String str) {
        HashMap<String, Float> map = this.f28691s0;
        if (map == null || !map.containsKey(str)) {
            return 0.0f;
        }
        return this.f28691s0.get(str).floatValue();
    }

    public final float u(String str) {
        HashMap<String, Float> map = this.f28689q0;
        if (map.containsKey(str)) {
            return map.get(str).floatValue();
        }
        return 0.0f;
    }

    public final float v(String str) {
        HashMap<String, Float> map = this.f28690r0;
        if (map == null || !map.containsKey(str)) {
            return 0.0f;
        }
        return this.f28690r0.get(str).floatValue();
    }

    public final float w(String str) {
        HashMap<String, Float> map = this.f28688p0;
        if (map.containsKey(str)) {
            return map.get(str).floatValue();
        }
        return 0.0f;
    }
}
