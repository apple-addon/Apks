package p312p1;

import java.util.ArrayList;
import p291o1.r0;
import p447w1.C6559n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W0 implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f67862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f67863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Float f67864c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f67865d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C6559n f67866e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C6559n f67867f = null;

    public W0(int i10, ArrayList arrayList) {
        this.f67862a = i10;
        this.f67863b = arrayList;
    }

    @Override // p291o1.r0
    public final boolean Z0() {
        return this.f67863b.contains(this);
    }
}
