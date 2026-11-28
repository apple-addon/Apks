package p283ne;

/* JADX INFO: renamed from: ne.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractDialogInterfaceOnClickListenerC5548x implements android.content.DialogInterface.OnClickListener {
    public abstract void a();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(android.content.DialogInterface r1, int r2) {
            r0 = this;
            r0.a()     // Catch: java.lang.Throwable -> L4 android.content.ActivityNotFoundException -> L6
            goto Ld
        L4:
            r0 = move-exception
            goto L11
        L6:
            java.lang.String r0 = android.os.Build.FINGERPRINT     // Catch: java.lang.Throwable -> L4
            java.lang.String r2 = "generic"
            r0.contains(r2)     // Catch: java.lang.Throwable -> L4
        Ld:
            r1.dismiss()
            return
        L11:
            r1.dismiss()
            throw r0
    }
}
