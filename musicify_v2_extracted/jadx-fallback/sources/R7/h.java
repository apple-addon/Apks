package R7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends com.apple.android.music.common.w0 implements R7.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R7.h.a f16956c;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.apple.android.music.model.BaseCollectionItemView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f16957a;

        public a(java.lang.String r1) {
                r0 = this;
                r0.f16957a = r1
                r0.<init>()
                return
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getSubTitle() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getTitle() {
                r0 = this;
                java.lang.String r0 = r0.f16957a
                if (r0 != 0) goto L6
                java.lang.String r0 = ""
            L6:
                return r0
        }
    }

    public h(java.lang.String r2) {
            r1 = this;
            r1.<init>()
            R7.h$a r0 = new R7.h$a
            r0.<init>(r2)
            r1.f16956c = r0
            return
    }

    @Override // R7.f
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int r1) {
            r0 = this;
            r0 = 1112(0x458, float:1.558E-42)
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            R7.h$a r0 = r0.f16956c
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // R7.f
    public final int getViewCount() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // R7.f
    public final java.lang.String j() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }
}
