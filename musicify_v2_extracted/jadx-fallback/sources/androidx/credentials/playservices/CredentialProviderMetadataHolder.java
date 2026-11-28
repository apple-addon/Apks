package androidx.credentials.playservices;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/credentials/playservices/CredentialProviderMetadataHolder;", "Landroid/app/Service;", "<init>", "()V", "a", "credentials-play-services-auth_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CredentialProviderMetadataHolder extends android.app.Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.credentials.playservices.CredentialProviderMetadataHolder.a f30544a;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends android.os.Binder {
    }

    public CredentialProviderMetadataHolder() {
            r1 = this;
            r1.<init>()
            androidx.credentials.playservices.CredentialProviderMetadataHolder$a r0 = new androidx.credentials.playservices.CredentialProviderMetadataHolder$a
            r0.<init>()
            r1.f30544a = r0
            return
    }

    @Override // android.app.Service
    public final android.os.IBinder onBind(android.content.Intent r2) {
            r1 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.credentials.playservices.CredentialProviderMetadataHolder$a r1 = r1.f30544a
            return r1
    }
}
