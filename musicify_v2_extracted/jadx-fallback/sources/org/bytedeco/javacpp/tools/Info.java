package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Info {
    java.lang.String[] annotations;
    java.lang.String base;
    boolean beanify;
    boolean cast;
    java.lang.String[] cppNames;
    java.lang.String cppText;
    java.lang.String[] cppTypes;
    boolean define;
    boolean enumerate;
    boolean flatten;
    boolean friendly;
    boolean immutable;
    java.lang.String[] javaNames;
    java.lang.String javaText;
    java.lang.String[] linePatterns;
    boolean objectify;
    java.lang.String[] pointerTypes;
    boolean purify;
    boolean skip;
    boolean skipDefaults;
    boolean translate;
    boolean upcast;
    java.lang.String[] valueTypes;
    boolean virtualize;

    public Info() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.cppNames = r0
            r2.javaNames = r0
            r2.annotations = r0
            r2.cppTypes = r0
            r2.valueTypes = r0
            r2.pointerTypes = r0
            r2.linePatterns = r0
            r1 = 0
            r2.cast = r1
            r2.define = r1
            r2.enumerate = r1
            r2.flatten = r1
            r2.friendly = r1
            r2.immutable = r1
            r2.beanify = r1
            r2.objectify = r1
            r2.translate = r1
            r2.skip = r1
            r2.skipDefaults = r1
            r2.purify = r1
            r2.upcast = r1
            r2.virtualize = r1
            r2.base = r0
            r2.cppText = r0
            r2.javaText = r0
            return
    }

    public Info(org.bytedeco.javacpp.tools.Info r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.cppNames = r0
            r2.javaNames = r0
            r2.annotations = r0
            r2.cppTypes = r0
            r2.valueTypes = r0
            r2.pointerTypes = r0
            r2.linePatterns = r0
            r1 = 0
            r2.cast = r1
            r2.define = r1
            r2.enumerate = r1
            r2.flatten = r1
            r2.friendly = r1
            r2.immutable = r1
            r2.beanify = r1
            r2.objectify = r1
            r2.translate = r1
            r2.skip = r1
            r2.skipDefaults = r1
            r2.purify = r1
            r2.upcast = r1
            r2.virtualize = r1
            r2.base = r0
            r2.cppText = r0
            r2.javaText = r0
            java.lang.String[] r1 = r3.cppNames
            if (r1 == 0) goto L40
            java.lang.Object r1 = r1.clone()
            java.lang.String[] r1 = (java.lang.String[]) r1
            goto L41
        L40:
            r1 = r0
        L41:
            r2.cppNames = r1
            java.lang.String[] r1 = r3.javaNames
            if (r1 == 0) goto L4e
            java.lang.Object r1 = r1.clone()
            java.lang.String[] r1 = (java.lang.String[]) r1
            goto L4f
        L4e:
            r1 = r0
        L4f:
            r2.javaNames = r1
            java.lang.String[] r1 = r3.annotations
            if (r1 == 0) goto L5c
            java.lang.Object r1 = r1.clone()
            java.lang.String[] r1 = (java.lang.String[]) r1
            goto L5d
        L5c:
            r1 = r0
        L5d:
            r2.annotations = r1
            java.lang.String[] r1 = r3.cppTypes
            if (r1 == 0) goto L6a
            java.lang.Object r1 = r1.clone()
            java.lang.String[] r1 = (java.lang.String[]) r1
            goto L6b
        L6a:
            r1 = r0
        L6b:
            r2.cppTypes = r1
            java.lang.String[] r1 = r3.valueTypes
            if (r1 == 0) goto L78
            java.lang.Object r1 = r1.clone()
            java.lang.String[] r1 = (java.lang.String[]) r1
            goto L79
        L78:
            r1 = r0
        L79:
            r2.valueTypes = r1
            java.lang.String[] r1 = r3.pointerTypes
            if (r1 == 0) goto L86
            java.lang.Object r1 = r1.clone()
            java.lang.String[] r1 = (java.lang.String[]) r1
            goto L87
        L86:
            r1 = r0
        L87:
            r2.pointerTypes = r1
            java.lang.String[] r1 = r3.linePatterns
            if (r1 == 0) goto L93
            java.lang.Object r0 = r1.clone()
            java.lang.String[] r0 = (java.lang.String[]) r0
        L93:
            r2.linePatterns = r0
            boolean r0 = r3.cast
            r2.cast = r0
            boolean r0 = r3.define
            r2.define = r0
            boolean r0 = r3.enumerate
            r2.enumerate = r0
            boolean r0 = r3.flatten
            r2.flatten = r0
            boolean r0 = r3.friendly
            r2.friendly = r0
            boolean r0 = r3.immutable
            r2.immutable = r0
            boolean r0 = r3.beanify
            r2.beanify = r0
            boolean r0 = r3.objectify
            r2.objectify = r0
            boolean r0 = r3.translate
            r2.translate = r0
            boolean r0 = r3.skip
            r2.skip = r0
            boolean r0 = r3.skipDefaults
            r2.skipDefaults = r0
            boolean r0 = r3.purify
            r2.purify = r0
            boolean r0 = r3.upcast
            r2.upcast = r0
            boolean r0 = r3.virtualize
            r2.virtualize = r0
            java.lang.String r0 = r3.base
            r2.base = r0
            java.lang.String r0 = r3.cppText
            r2.cppText = r0
            java.lang.String r3 = r3.javaText
            r2.javaText = r3
            return
    }

    public Info(java.lang.String... r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.javaNames = r0
            r2.annotations = r0
            r2.cppTypes = r0
            r2.valueTypes = r0
            r2.pointerTypes = r0
            r2.linePatterns = r0
            r1 = 0
            r2.cast = r1
            r2.define = r1
            r2.enumerate = r1
            r2.flatten = r1
            r2.friendly = r1
            r2.immutable = r1
            r2.beanify = r1
            r2.objectify = r1
            r2.translate = r1
            r2.skip = r1
            r2.skipDefaults = r1
            r2.purify = r1
            r2.upcast = r1
            r2.virtualize = r1
            r2.base = r0
            r2.cppText = r0
            r2.javaText = r0
            r2.cppNames = r3
            return
    }

    public org.bytedeco.javacpp.tools.Info annotations(java.lang.String... r1) {
            r0 = this;
            r0.annotations = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info base(java.lang.String r1) {
            r0 = this;
            r0.base = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info beanify() {
            r1 = this;
            r0 = 1
            r1.beanify = r0
            return r1
    }

    public org.bytedeco.javacpp.tools.Info beanify(boolean r1) {
            r0 = this;
            r0.beanify = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info cast() {
            r1 = this;
            r0 = 1
            r1.cast = r0
            return r1
    }

    public org.bytedeco.javacpp.tools.Info cast(boolean r1) {
            r0 = this;
            r0.cast = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info cppNames(java.lang.String... r1) {
            r0 = this;
            r0.cppNames = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info cppText(java.lang.String r1) {
            r0 = this;
            r0.cppText = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info cppTypes(java.lang.String... r1) {
            r0 = this;
            r0.cppTypes = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info define() {
            r1 = this;
            r0 = 1
            r1.define = r0
            return r1
    }

    public org.bytedeco.javacpp.tools.Info define(boolean r1) {
            r0 = this;
            r0.define = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info enumerate() {
            r1 = this;
            r0 = 1
            r1.enumerate = r0
            return r1
    }

    public org.bytedeco.javacpp.tools.Info enumerate(boolean r1) {
            r0 = this;
            r0.enumerate = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info flatten() {
            r1 = this;
            r0 = 1
            r1.flatten = r0
            return r1
    }

    public org.bytedeco.javacpp.tools.Info flatten(boolean r1) {
            r0 = this;
            r0.flatten = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info friendly() {
            r1 = this;
            r0 = 1
            r1.friendly = r0
            return r1
    }

    public org.bytedeco.javacpp.tools.Info friendly(boolean r1) {
            r0 = this;
            r0.friendly = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info immutable() {
            r1 = this;
            r0 = 1
            r1.immutable = r0
            return r1
    }

    public org.bytedeco.javacpp.tools.Info immutable(boolean r1) {
            r0 = this;
            r0.immutable = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info javaNames(java.lang.String... r1) {
            r0 = this;
            r0.javaNames = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info javaText(java.lang.String r1) {
            r0 = this;
            r0.javaText = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info linePatterns(java.lang.String... r1) {
            r0 = this;
            r0.linePatterns = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info objectify() {
            r1 = this;
            r0 = 1
            r1.objectify = r0
            return r1
    }

    public org.bytedeco.javacpp.tools.Info objectify(boolean r1) {
            r0 = this;
            r0.objectify = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info pointerTypes(java.lang.String... r1) {
            r0 = this;
            r0.pointerTypes = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info purify() {
            r1 = this;
            r0 = 1
            r1.purify = r0
            return r1
    }

    public org.bytedeco.javacpp.tools.Info purify(boolean r1) {
            r0 = this;
            r0.purify = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info skip() {
            r1 = this;
            r0 = 1
            r1.skip = r0
            return r1
    }

    public org.bytedeco.javacpp.tools.Info skip(boolean r1) {
            r0 = this;
            r0.skip = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info skipDefaults() {
            r1 = this;
            r0 = 1
            r1.skipDefaults = r0
            return r1
    }

    public org.bytedeco.javacpp.tools.Info skipDefaults(boolean r1) {
            r0 = this;
            r0.skipDefaults = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info translate() {
            r1 = this;
            r0 = 1
            r1.translate = r0
            return r1
    }

    public org.bytedeco.javacpp.tools.Info translate(boolean r1) {
            r0 = this;
            r0.translate = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info upcast() {
            r1 = this;
            r0 = 1
            r1.upcast = r0
            return r1
    }

    public org.bytedeco.javacpp.tools.Info upcast(boolean r1) {
            r0 = this;
            r0.upcast = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info valueTypes(java.lang.String... r1) {
            r0 = this;
            r0.valueTypes = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Info virtualize() {
            r1 = this;
            r0 = 1
            r1.virtualize = r0
            return r1
    }

    public org.bytedeco.javacpp.tools.Info virtualize(boolean r1) {
            r0 = this;
            r0.virtualize = r1
            return r0
    }
}
