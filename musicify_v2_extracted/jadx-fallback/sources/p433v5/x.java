package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v5.x.a f77392a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v5.x.b f77393b = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.util.Property<android.view.View, java.lang.Float> {
        @Override // android.util.Property
        public final java.lang.Float get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                float r0 = r1.getTransitionAlpha()
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r1, java.lang.Float r2) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                java.lang.Float r2 = (java.lang.Float) r2
                float r0 = r2.floatValue()
                r1.setTransitionAlpha(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends android.util.Property<android.view.View, android.graphics.Rect> {
        @Override // android.util.Property
        public final android.graphics.Rect get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                android.graphics.Rect r0 = r1.getClipBounds()
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r1, android.graphics.Rect r2) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                android.graphics.Rect r2 = (android.graphics.Rect) r2
                r1.setClipBounds(r2)
                return
        }
    }

    static {
            v5.x$a r0 = new v5.x$a
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            java.lang.String r2 = "translationAlpha"
            r0.<init>(r1, r2)
            p433v5.x.f77392a = r0
            v5.x$b r0 = new v5.x$b
            java.lang.Class<android.graphics.Rect> r1 = android.graphics.Rect.class
            java.lang.String r2 = "clipBounds"
            r0.<init>(r1, r2)
            p433v5.x.f77393b = r0
            return
    }
}
