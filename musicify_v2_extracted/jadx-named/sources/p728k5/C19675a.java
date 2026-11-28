package p728k5;

import android.os.Bundle;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10083v;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p118F9.C1364j;
import p843r2.C22902c;

/* JADX INFO: renamed from: k5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19675a implements InterfaceC9129A {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19679e f63476a;

    /* JADX INFO: renamed from: k5.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements C19677c.b {

        /* JADX INFO: renamed from: a */
        public final LinkedHashSet f63477a;

        public a(C19677c registry) {
            C19981l.m26525g(registry, "registry");
            this.f63477a = new LinkedHashSet();
            registry.m26260c("androidx.savedstate.Restarter", this);
        }

        @Override // p728k5.C19677c.b
        /* JADX INFO: renamed from: a */
        public final Bundle mo12148a() {
            Bundle bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
            C19680f.m26266c("classes_to_restore", C10083v.m14426M0(this.f63477a), bundleM29230a);
            return bundleM29230a;
        }
    }

    public C19675a(InterfaceC19679e owner) {
        C19981l.m26525g(owner, "owner");
        this.f63476a = owner;
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        if (aVar != AbstractC9187u.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        interfaceC9131C.getLifecycle().mo12772d(this);
        InterfaceC19679e interfaceC19679e = this.f63476a;
        Bundle bundleM26258a = interfaceC19679e.getSavedStateRegistry().m26258a("androidx.savedstate.Restarter");
        if (bundleM26258a == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleM26258a.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        for (String str : stringArrayList) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, C19675a.class.getClassLoader()).asSubclass(C19677c.a.class);
                C19981l.m26522d(clsAsSubclass);
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    try {
                        Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                        C19981l.m26522d(objNewInstance);
                        ((C19677c.a) objNewInstance).mo12822a(interfaceC19679e);
                    } catch (Exception e10) {
                        throw new RuntimeException(C0001b.m5e("Failed to instantiate ", str), e10);
                    }
                } catch (NoSuchMethodException e11) {
                    throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
                }
            } catch (ClassNotFoundException e12) {
                throw new RuntimeException(C1364j.m2297c("Class ", str, " wasn't found"), e12);
            }
        }
    }
}
