package p218k5;

import A.b;
import F9.j;
import android.os.Bundle;
import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.v;
import p352r2.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f61872a;

    /* JADX INFO: renamed from: k5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0736a implements c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedHashSet f61873a;

        public C0736a(c registry) {
            l.g(registry, "registry");
            this.f61873a = new LinkedHashSet();
            registry.c("androidx.savedstate.Restarter", this);
        }

        @Override // k5.c.b
        public final Bundle a() {
            Bundle bundleA = c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
            f.c("classes_to_restore", v.M0(this.f61873a), bundleA);
            return bundleA;
        }
    }

    public a(e owner) {
        l.g(owner, "owner");
        this.f61872a = owner;
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        if (aVar != AbstractC2922u.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        c10.getLifecycle().d(this);
        e eVar = this.f61872a;
        Bundle bundleA = eVar.getSavedStateRegistry().a("androidx.savedstate.Restarter");
        if (bundleA == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        for (String str : stringArrayList) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, a.class.getClassLoader()).asSubclass(c.a.class);
                l.d(clsAsSubclass);
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    try {
                        Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                        l.d(objNewInstance);
                        ((c.a) objNewInstance).a(eVar);
                    } catch (Exception e10) {
                        throw new RuntimeException(b.e("Failed to instantiate ", str), e10);
                    }
                } catch (NoSuchMethodException e11) {
                    throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
                }
            } catch (ClassNotFoundException e12) {
                throw new RuntimeException(j.c("Class ", str, " wasn't found"), e12);
            }
        }
    }
}
