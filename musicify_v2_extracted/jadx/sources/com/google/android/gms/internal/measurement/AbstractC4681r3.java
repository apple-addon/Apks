package com.google.android.gms.internal.measurement;

import I3.C1283d;
import com.google.android.gms.internal.measurement.C4612h3;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4681r3<T extends C4612h3> {
    public static C4612h3 a() {
        String strD;
        ClassLoader classLoader = AbstractC4681r3.class.getClassLoader();
        if (C4612h3.class.equals(C4612h3.class)) {
            strD = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!C4612h3.class.getPackage().equals(AbstractC4681r3.class.getPackage())) {
                throw new IllegalArgumentException(C4612h3.class.getName());
            }
            strD = C1283d.d(C4612h3.class.getPackage().getName(), ".BlazeGenerated", C4612h3.class.getSimpleName(), "Loader");
        }
        try {
            try {
                try {
                    try {
                        try {
                            return (C4612h3) C4612h3.class.cast(((AbstractC4681r3) Class.forName(strD, true, classLoader).getConstructor(new Class[0]).newInstance(new Object[0])).b());
                        } catch (InvocationTargetException e10) {
                            throw new IllegalStateException(e10);
                        }
                    } catch (InstantiationException e11) {
                        throw new IllegalStateException(e11);
                    }
                } catch (IllegalAccessException e12) {
                    throw new IllegalStateException(e12);
                } catch (NoSuchMethodException e13) {
                    throw new IllegalStateException(e13);
                }
            } catch (ClassNotFoundException unused) {
                Iterator it = Arrays.asList(new AbstractC4681r3[0]).iterator();
                ArrayList arrayList = new ArrayList();
                while (it.hasNext()) {
                    try {
                        arrayList.add((C4612h3) C4612h3.class.cast(((AbstractC4681r3) it.next()).b()));
                    } catch (ServiceConfigurationError e14) {
                        Logger.getLogger(AbstractC4591e3.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(C4612h3.class.getSimpleName()), (Throwable) e14);
                    }
                }
                if (arrayList.size() == 1) {
                    return (C4612h3) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (C4612h3) C4612h3.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e15) {
                    throw new IllegalStateException(e15);
                } catch (NoSuchMethodException e16) {
                    throw new IllegalStateException(e16);
                } catch (InvocationTargetException e17) {
                    throw new IllegalStateException(e17);
                }
            }
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }

    public abstract T b();
}
