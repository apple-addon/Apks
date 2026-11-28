package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.C17170h3;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;
import p174I3.C2212d;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17240r3<T extends C17170h3> {
    /* JADX INFO: renamed from: a */
    public static C17170h3 m21668a() {
        String strM3577d;
        ClassLoader classLoader = AbstractC17240r3.class.getClassLoader();
        if (C17170h3.class.equals(C17170h3.class)) {
            strM3577d = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!C17170h3.class.getPackage().equals(AbstractC17240r3.class.getPackage())) {
                throw new IllegalArgumentException(C17170h3.class.getName());
            }
            strM3577d = C2212d.m3577d(C17170h3.class.getPackage().getName(), ".BlazeGenerated", C17170h3.class.getSimpleName(), "Loader");
        }
        try {
            try {
                try {
                    try {
                        try {
                            return (C17170h3) C17170h3.class.cast(((AbstractC17240r3) Class.forName(strM3577d, true, classLoader).getConstructor(new Class[0]).newInstance(new Object[0])).m21669b());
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
                Iterator it = Arrays.asList(new AbstractC17240r3[0]).iterator();
                ArrayList arrayList = new ArrayList();
                while (it.hasNext()) {
                    try {
                        arrayList.add((C17170h3) C17170h3.class.cast(((AbstractC17240r3) it.next()).m21669b()));
                    } catch (ServiceConfigurationError e14) {
                        Logger.getLogger(AbstractC17147e3.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(C17170h3.class.getSimpleName()), (Throwable) e14);
                    }
                }
                if (arrayList.size() == 1) {
                    return (C17170h3) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (C17170h3) C17170h3.class.getMethod("combine", Collection.class).invoke(null, arrayList);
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

    /* JADX INFO: renamed from: b */
    public abstract T m21669b();
}
