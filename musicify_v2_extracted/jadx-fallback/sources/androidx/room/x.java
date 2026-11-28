package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b'\u0018\u00002\u00020\u0001:\u0001\u001dB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0012\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0014\u0010\rJ\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0015\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001c\u0010\u001b¨\u0006\u001e"}, d2 = {"Landroidx/room/x;", "Landroidx/room/y;", "", "version", "", "identityHash", "legacyIdentityHash", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "Lo5/a;", "connection", "", "onCreate", "(Lo5/a;)V", "onPreMigrate", "Landroidx/room/x$a;", "onValidateSchema", "(Lo5/a;)Landroidx/room/x$a;", "onPostMigrate", "onOpen", "createAllTables", "dropAllTables", "I", "getVersion", "()I", "Ljava/lang/String;", "getIdentityHash", "()Ljava/lang/String;", "getLegacyIdentityHash", "a", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class x implements androidx.room.y {
    private final java.lang.String identityHash;
    private final java.lang.String legacyIdentityHash;
    private final int version;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f33846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f33847b;

        public a(boolean r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f33846a = r1
                r0.f33847b = r2
                return
        }
    }

    public x(int r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "identityHash"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "legacyIdentityHash"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.version = r2
            r1.identityHash = r3
            r1.legacyIdentityHash = r4
            return
    }

    public abstract void createAllTables(p295o5.a r1);

    public abstract void dropAllTables(p295o5.a r1);

    public final java.lang.String getIdentityHash() {
            r0 = this;
            java.lang.String r0 = r0.identityHash
            return r0
    }

    public final java.lang.String getLegacyIdentityHash() {
            r0 = this;
            java.lang.String r0 = r0.legacyIdentityHash
            return r0
    }

    public final int getVersion() {
            r0 = this;
            int r0 = r0.version
            return r0
    }

    public abstract void onCreate(p295o5.a r1);

    public abstract void onOpen(p295o5.a r1);

    public abstract void onPostMigrate(p295o5.a r1);

    public abstract void onPreMigrate(p295o5.a r1);

    public abstract androidx.room.x.a onValidateSchema(p295o5.a r1);
}
