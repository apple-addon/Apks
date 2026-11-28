package com.google.gson;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FieldAttributes {
    private final java.lang.reflect.Field field;

    public FieldAttributes(java.lang.reflect.Field r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.field = r1
            return
    }

    public <T extends java.lang.annotation.Annotation> T getAnnotation(java.lang.Class<T> r1) {
            r0 = this;
            java.lang.reflect.Field r0 = r0.field
            java.lang.annotation.Annotation r0 = r0.getAnnotation(r1)
            return r0
    }

    public java.util.Collection<java.lang.annotation.Annotation> getAnnotations() {
            r0 = this;
            java.lang.reflect.Field r0 = r0.field
            java.lang.annotation.Annotation[] r0 = r0.getAnnotations()
            java.util.List r0 = java.util.Arrays.asList(r0)
            return r0
    }

    public java.lang.Class<?> getDeclaredClass() {
            r0 = this;
            java.lang.reflect.Field r0 = r0.field
            java.lang.Class r0 = r0.getType()
            return r0
    }

    public java.lang.reflect.Type getDeclaredType() {
            r0 = this;
            java.lang.reflect.Field r0 = r0.field
            java.lang.reflect.Type r0 = r0.getGenericType()
            return r0
    }

    public java.lang.Class<?> getDeclaringClass() {
            r0 = this;
            java.lang.reflect.Field r0 = r0.field
            java.lang.Class r0 = r0.getDeclaringClass()
            return r0
    }

    public java.lang.String getName() {
            r0 = this;
            java.lang.reflect.Field r0 = r0.field
            java.lang.String r0 = r0.getName()
            return r0
    }

    public boolean hasModifier(int r1) {
            r0 = this;
            java.lang.reflect.Field r0 = r0.field
            int r0 = r0.getModifiers()
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.reflect.Field r0 = r0.field
            java.lang.String r0 = r0.toString()
            return r0
    }
}
