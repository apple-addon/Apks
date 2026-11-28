package org.bytedeco.javacpp.tools;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MethodInformation {
    boolean allocator;
    int allocatorMax;
    Annotation[] annotations;
    boolean arrayAllocator;
    boolean bufferGetter;
    Class<?> cls;
    boolean criticalRegion;
    boolean deallocator;
    int dim;
    boolean memberGetter;
    String[] memberName;
    boolean memberSetter;
    Method method;
    int modifiers;
    String name;
    boolean noOffset;
    boolean noReturnGetter;
    boolean overloaded;
    Method pairedMethod;
    Annotation[][] parameterAnnotations;
    boolean[] parameterRaw;
    Class<?>[] parameterTypes;
    boolean returnRaw;
    Class<?> returnType;
    Class<?> throwsException;
    boolean valueGetter;
    boolean valueSetter;
    boolean withEnv;
}
