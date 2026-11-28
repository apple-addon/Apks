package p452w6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f80338a;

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

        public static a a(int i10) {
            return allValues[i10];
        }
    }

    public c(a aVar) {
        this.f80338a = aVar;
    }
}
