package p926w6;

/* JADX INFO: renamed from: w6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C24320c {

    /* JADX INFO: renamed from: a */
    public a f82168a;

    /* JADX INFO: renamed from: w6.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        REVISION_NUMBER_UPDATE(0),
        ENTITY_CHANGE_EVENT(1),
        FORCE_REFRESH(2);

        private static a[] allValues = values();
        private final int eventType;

        a(int i10) {
            this.eventType = i10;
        }

        /* JADX INFO: renamed from: a */
        public static a m30531a(int i10) {
            return allValues[i10];
        }
    }

    public C24320c(a aVar) {
        this.f82168a = aVar;
    }
}
