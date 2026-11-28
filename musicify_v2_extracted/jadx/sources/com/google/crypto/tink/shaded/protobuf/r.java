package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4866q f55519a = new C4866q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC4865p<?> f55520b;

    static {
        AbstractC4865p<?> abstractC4865p;
        try {
            abstractC4865p = (AbstractC4865p) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            abstractC4865p = null;
        }
        f55520b = abstractC4865p;
    }
}
