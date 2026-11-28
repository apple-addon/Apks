package p018Ai;

import bi.C10076o;
import dj.C18163b;
import dj.C18164c;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p291Ni.C4003B;

/* JADX INFO: renamed from: Ai.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0141b {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashSet f466a;

    /* JADX INFO: renamed from: b */
    public static final C18163b f467b;

    static {
        List<C18164c> listM14390t = C10076o.m14390t(C4003B.f13623a, C4003B.f13630h, C4003B.f13631i, C4003B.f13625c, C4003B.f13626d, C4003B.f13628f);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (C18164c topLevelFqName : listM14390t) {
            C19981l.m26525g(topLevelFqName, "topLevelFqName");
            linkedHashSet.add(new C18163b(topLevelFqName.m24169b(), topLevelFqName.f58406a.m24177f()));
        }
        f466a = linkedHashSet;
        C18164c REPEATABLE_ANNOTATION = C4003B.f13629g;
        C19981l.m26524f(REPEATABLE_ANNOTATION, "REPEATABLE_ANNOTATION");
        f467b = new C18163b(REPEATABLE_ANNOTATION.m24169b(), REPEATABLE_ANNOTATION.f58406a.m24177f());
    }
}
