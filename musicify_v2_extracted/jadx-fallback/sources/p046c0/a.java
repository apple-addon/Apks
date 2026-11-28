package p046c0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p308oi.s {
    @Override // p308oi.s
    public final java.lang.Object k(java.lang.Object r3, java.lang.Object r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
            r2 = this;
            android.content.Context r3 = (android.content.Context) r3
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r2 = r5.booleanValue()
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            z1.W r7 = (p507z1.W) r7
            long r0 = r7.f86329a
            int r5 = p507z1.W.g(r0)
            long r0 = r7.f86329a
            int r7 = p507z1.W.f(r0)
            java.lang.CharSequence r5 = r6.subSequence(r5, r7)
            java.lang.String r5 = r5.toString()
            android.content.Intent r6 = new android.content.Intent
            r6.<init>()
            java.lang.String r7 = "android.intent.action.PROCESS_TEXT"
            android.content.Intent r6 = r6.setAction(r7)
            java.lang.String r7 = "text/plain"
            android.content.Intent r6 = r6.setType(r7)
            java.lang.String r7 = "android.intent.extra.PROCESS_TEXT_READONLY"
            android.content.Intent r2 = r6.putExtra(r7, r2)
            android.content.pm.ActivityInfo r4 = r4.activityInfo
            java.lang.String r6 = r4.packageName
            java.lang.String r4 = r4.name
            android.content.Intent r2 = r2.setClassName(r6, r4)
            java.lang.String r4 = "android.intent.extra.PROCESS_TEXT"
            r2.putExtra(r4, r5)
            r3.startActivity(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
