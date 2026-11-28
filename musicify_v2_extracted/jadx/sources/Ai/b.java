package Ai;

import Ni.B;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.o;
import p087dj.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p087dj.b f495b;

    static {
        List<c> listT = o.t(B.f13453a, B.f13460h, B.f13461i, B.f13455c, B.f13456d, B.f13458f);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (c topLevelFqName : listT) {
            l.g(topLevelFqName, "topLevelFqName");
            linkedHashSet.add(new p087dj.b(topLevelFqName.b(), topLevelFqName.f56897a.f()));
        }
        f494a = linkedHashSet;
        c REPEATABLE_ANNOTATION = B.f13459g;
        l.f(REPEATABLE_ANNOTATION, "REPEATABLE_ANNOTATION");
        f495b = new p087dj.b(REPEATABLE_ANNOTATION.b(), REPEATABLE_ANNOTATION.f56897a.f());
    }
}
