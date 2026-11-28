package Ni;

/* JADX INFO: renamed from: Ni.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1685k {
    public static /* synthetic */ void a(int r6) {
            r0 = 3
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r3 = 1
            r4 = 2
            if (r6 == r3) goto L16
            if (r6 == r4) goto L16
            if (r6 == r0) goto L11
            java.lang.String r5 = "propertyDescriptor"
            r1[r2] = r5
            goto L1a
        L11:
            java.lang.String r5 = "memberDescriptor"
            r1[r2] = r5
            goto L1a
        L16:
            java.lang.String r5 = "companionObject"
            r1[r2] = r5
        L1a:
            java.lang.String r2 = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil"
            r1[r3] = r2
            if (r6 == r3) goto L33
            if (r6 == r4) goto L2e
            if (r6 == r0) goto L29
            java.lang.String r6 = "isPropertyWithBackingFieldInOuterClass"
            r1[r4] = r6
            goto L37
        L29:
            java.lang.String r6 = "hasJvmFieldAnnotation"
            r1[r4] = r6
            goto L37
        L2e:
            java.lang.String r6 = "isMappedIntrinsicCompanionObject"
            r1[r4] = r6
            goto L37
        L33:
            java.lang.String r6 = "isClassCompanionObjectWithBackingFieldsInOuter"
            r1[r4] = r6
        L37:
            java.lang.String r6 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r6 = java.lang.String.format(r6, r1)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r6)
            throw r0
    }
}
