package p552aj;

import kotlin.jvm.internal.C19981l;
import p515Yi.C8003h;
import p515Yi.C8008m;
import p515Yi.C8011p;
import p515Yi.C8015t;

/* JADX INFO: renamed from: aj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8555f {
    /* JADX INFO: renamed from: a */
    public static final C8011p m11047a(C8011p c8011p, C8556g c8556g) {
        C19981l.m26525g(c8011p, "<this>");
        int i10 = c8011p.f27674c;
        if ((i10 & 256) == 256) {
            return c8011p.f27684y;
        }
        if ((i10 & 512) == 512) {
            return c8556g.m11052a(c8011p.f27667H);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final C8011p m11048b(C8003h c8003h, C8556g typeTable) {
        C19981l.m26525g(c8003h, "<this>");
        C19981l.m26525g(typeTable, "typeTable");
        int i10 = c8003h.f27542c;
        if ((i10 & 32) == 32) {
            return c8003h.f27549k;
        }
        if ((i10 & 64) == 64) {
            return typeTable.m11052a(c8003h.f27550l);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final C8011p m11049c(C8003h c8003h, C8556g typeTable) {
        C19981l.m26525g(c8003h, "<this>");
        C19981l.m26525g(typeTable, "typeTable");
        int i10 = c8003h.f27542c;
        if ((i10 & 8) == 8) {
            C8011p c8011p = c8003h.f27546g;
            C19981l.m26524f(c8011p, "getReturnType(...)");
            return c8011p;
        }
        if ((i10 & 16) == 16) {
            return typeTable.m11052a(c8003h.f27547h);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    /* JADX INFO: renamed from: d */
    public static final C8011p m11050d(C8008m c8008m, C8556g typeTable) {
        C19981l.m26525g(c8008m, "<this>");
        C19981l.m26525g(typeTable, "typeTable");
        int i10 = c8008m.f27610c;
        if ((i10 & 8) == 8) {
            C8011p c8011p = c8008m.f27614g;
            C19981l.m26524f(c8011p, "getReturnType(...)");
            return c8011p;
        }
        if ((i10 & 16) == 16) {
            return typeTable.m11052a(c8008m.f27615h);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    /* JADX INFO: renamed from: e */
    public static final C8011p m11051e(C8015t c8015t, C8556g typeTable) {
        C19981l.m26525g(typeTable, "typeTable");
        int i10 = c8015t.f27774c;
        if ((i10 & 4) == 4) {
            C8011p c8011p = c8015t.f27777f;
            C19981l.m26524f(c8011p, "getType(...)");
            return c8011p;
        }
        if ((i10 & 8) == 8) {
            return typeTable.m11052a(c8015t.f27778g);
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }
}
