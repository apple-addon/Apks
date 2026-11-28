package na;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends androidx.room.AbstractC2972f<na.a> {
    @Override // androidx.room.AbstractC2972f
    public final void bind(p295o5.c r1, na.a r2) {
            r0 = this;
            na.a r2 = (na.a) r2
            java.lang.String r0 = "statement"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 1
            r2 = 0
            r1.J(r0, r2)
            throw r2
    }

    @Override // androidx.room.AbstractC2972f
    public final java.lang.String createQuery() {
            r0 = this;
            java.lang.String r0 = "INSERT OR IGNORE INTO `channel_checkpoints` (`environment`,`appId`,`channelId`,`checkpoint`) VALUES (?,?,?,?)"
            return r0
    }
}
