package p323P8;

import ai.C8535l;
import ai.C8543t;
import com.apple.android.music.foothill.impl.C12382d;
import com.apple.android.music.foothill.impl.C12383e;
import ee.C18289j;
import p064Ck.C0687e0;
import p344Q8.C4756a;
import p655g7.C18686d;

/* JADX INFO: renamed from: P8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4588a {

    /* JADX INFO: renamed from: d */
    public static C18686d f15510d;

    /* JADX INFO: renamed from: e */
    public static C18289j f15511e;

    /* JADX INFO: renamed from: f */
    public static C4588a f15512f;

    /* JADX INFO: renamed from: a */
    public final C18686d f15513a;

    /* JADX INFO: renamed from: b */
    public final C18289j f15514b;

    /* JADX INFO: renamed from: c */
    public final C8543t f15515c = C8535l.m11031b(new C0687e0(this, 2));

    public C4588a(C18686d c18686d, C18289j c18289j) {
        this.f15513a = c18686d;
        this.f15514b = c18289j;
    }

    /* JADX INFO: renamed from: a */
    public final C12382d m6894a() {
        return new C12382d(((C4756a) this.f15515c.getValue()).f15928a);
    }

    /* JADX INFO: renamed from: b */
    public final C12383e m6895b(String str) {
        C4756a c4756a = (C4756a) this.f15515c.getValue();
        c4756a.getClass();
        return new C12383e(str, c4756a.f15928a);
    }
}
