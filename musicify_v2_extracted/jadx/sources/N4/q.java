package N4;

import android.os.Bundle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f12883f;

    public q(a aVar) {
        this.f12878a = aVar.f12884a;
        this.f12879b = aVar.f12885b;
        this.f12880c = aVar.f12886c;
        this.f12881d = aVar.f12887d;
        this.f12882e = aVar.f12888e;
        Bundle bundle = aVar.f12889f;
        this.f12883f = bundle == null ? Bundle.EMPTY : new Bundle(bundle);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f12885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f12886c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f12887d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f12888e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Bundle f12889f;

        public a() {
            this.f12884a = 1;
            this.f12885b = true;
        }

        public a(q qVar) {
            this.f12884a = qVar.f12878a;
            this.f12886c = qVar.f12880c;
            this.f12887d = qVar.f12881d;
            this.f12885b = qVar.f12879b;
            this.f12888e = qVar.f12882e;
            Bundle bundle = qVar.f12883f;
            this.f12889f = bundle == null ? null : new Bundle(bundle);
        }
    }
}
