package W2;

import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0258b f24733a = C0258b.f24734a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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

    /* JADX INFO: renamed from: W2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0258b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0258b f24734a;

        static {
            C0258b c0258b = new C0258b();
            new LinkedHashMap();
            f24734a = c0258b;
        }
    }

    public static C0258b a(ComponentCallbacksC2867o componentCallbacksC2867o) {
        while (componentCallbacksC2867o != null) {
            if (componentCallbacksC2867o.isAdded()) {
                kotlin.jvm.internal.l.f(componentCallbacksC2867o.getParentFragmentManager(), "declaringFragment.parentFragmentManager");
            }
            componentCallbacksC2867o = componentCallbacksC2867o.getParentFragment();
        }
        return f24733a;
    }

    public static void b(k kVar) {
        if (G.M(3)) {
            kVar.f24735a.getClass();
        }
    }

    public static final void c(ComponentCallbacksC2867o fragment, String previousFragmentId) {
        kotlin.jvm.internal.l.g(fragment, "fragment");
        kotlin.jvm.internal.l.g(previousFragmentId, "previousFragmentId");
        b(new W2.a(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + previousFragmentId));
        a(fragment).getClass();
    }
}
