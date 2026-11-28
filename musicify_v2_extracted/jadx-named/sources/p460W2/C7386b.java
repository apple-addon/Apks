package p460W2;

import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ComponentCallbacksC9028o;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: W2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7386b {

    /* JADX INFO: renamed from: a */
    public static final b f25058a = b.f25059a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: W2.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a DETECT_FRAGMENT_REUSE;
        public static final a DETECT_FRAGMENT_TAG_USAGE;
        public static final a DETECT_RETAIN_INSTANCE_USAGE;
        public static final a DETECT_SET_USER_VISIBLE_HINT;
        public static final a DETECT_TARGET_FRAGMENT_USAGE;
        public static final a DETECT_WRONG_FRAGMENT_CONTAINER;
        public static final a DETECT_WRONG_NESTED_HIERARCHY;
        public static final a PENALTY_DEATH;
        public static final a PENALTY_LOG;

        static {
            a aVar = new a("PENALTY_LOG", 0);
            PENALTY_LOG = aVar;
            a aVar2 = new a("PENALTY_DEATH", 1);
            PENALTY_DEATH = aVar2;
            a aVar3 = new a("DETECT_FRAGMENT_REUSE", 2);
            DETECT_FRAGMENT_REUSE = aVar3;
            a aVar4 = new a("DETECT_FRAGMENT_TAG_USAGE", 3);
            DETECT_FRAGMENT_TAG_USAGE = aVar4;
            a aVar5 = new a("DETECT_WRONG_NESTED_HIERARCHY", 4);
            DETECT_WRONG_NESTED_HIERARCHY = aVar5;
            a aVar6 = new a("DETECT_RETAIN_INSTANCE_USAGE", 5);
            DETECT_RETAIN_INSTANCE_USAGE = aVar6;
            a aVar7 = new a("DETECT_SET_USER_VISIBLE_HINT", 6);
            DETECT_SET_USER_VISIBLE_HINT = aVar7;
            a aVar8 = new a("DETECT_TARGET_FRAGMENT_USAGE", 7);
            DETECT_TARGET_FRAGMENT_USAGE = aVar8;
            a aVar9 = new a("DETECT_WRONG_FRAGMENT_CONTAINER", 8);
            DETECT_WRONG_FRAGMENT_CONTAINER = aVar9;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: W2.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f25059a;

        static {
            b bVar = new b();
            new LinkedHashMap();
            f25059a = bVar;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m9833a(ComponentCallbacksC9028o componentCallbacksC9028o) {
        while (componentCallbacksC9028o != null) {
            if (componentCallbacksC9028o.isAdded()) {
                C19981l.m26524f(componentCallbacksC9028o.getParentFragmentManager(), "declaringFragment.parentFragmentManager");
            }
            componentCallbacksC9028o = componentCallbacksC9028o.getParentFragment();
        }
        return f25058a;
    }

    /* JADX INFO: renamed from: b */
    public static void m9834b(AbstractC7395k abstractC7395k) {
        if (AbstractC8989G.m12151M(3)) {
            abstractC7395k.f25060a.getClass();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9835c(ComponentCallbacksC9028o fragment, String previousFragmentId) {
        C19981l.m26525g(fragment, "fragment");
        C19981l.m26525g(previousFragmentId, "previousFragmentId");
        m9834b(new C7385a(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + previousFragmentId));
        m9833a(fragment).getClass();
    }
}
