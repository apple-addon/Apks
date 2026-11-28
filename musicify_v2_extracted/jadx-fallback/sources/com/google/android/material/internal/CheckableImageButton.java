package com.google.android.material.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CheckableImageButton extends p330q.C5734m implements android.widget.Checkable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f54886g = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f54887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f54888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f54889f;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p468x2.C6757a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.internal.CheckableImageButton f54890d;

        public a(com.google.android.material.internal.CheckableImageButton r1) {
                r0 = this;
                r0.f54890d = r1
                r0.<init>()
                return
        }

        @Override // p468x2.C6757a
        public final void c(android.view.View r1, android.view.accessibility.AccessibilityEvent r2) {
                r0 = this;
                super.c(r1, r2)
                com.google.android.material.internal.CheckableImageButton r0 = r0.f54890d
                boolean r0 = r0.f54887d
                r2.setChecked(r0)
                return
        }

        @Override // p468x2.C6757a
        public final void d(android.view.View r2, p488y2.j r3) {
                r1 = this;
                android.view.View$AccessibilityDelegate r0 = r1.f82839a
                android.view.accessibility.AccessibilityNodeInfo r3 = r3.f84798a
                r0.onInitializeAccessibilityNodeInfo(r2, r3)
                com.google.android.material.internal.CheckableImageButton r1 = r1.f54890d
                boolean r2 = r1.f54888e
                r3.setCheckable(r2)
                boolean r1 = r1.f54887d
                r3.setChecked(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends G2.a {
        public static final android.os.Parcelable.Creator<com.google.android.material.internal.CheckableImageButton.b> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f54891c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.ClassLoaderCreator<com.google.android.material.internal.CheckableImageButton.b> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    com.google.android.material.internal.CheckableImageButton$b r1 = new com.google.android.material.internal.CheckableImageButton$b
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final com.google.android.material.internal.CheckableImageButton.b createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    com.google.android.material.internal.CheckableImageButton$b r0 = new com.google.android.material.internal.CheckableImageButton$b
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    com.google.android.material.internal.CheckableImageButton$b[] r0 = new com.google.android.material.internal.CheckableImageButton.b[r1]
                    return r0
            }
        }

        static {
                com.google.android.material.internal.CheckableImageButton$b$a r0 = new com.google.android.material.internal.CheckableImageButton$b$a
                r0.<init>()
                com.google.android.material.internal.CheckableImageButton.b.CREATOR = r0
                return
        }

        public b(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r1.readInt()
                r2 = 1
                if (r1 != r2) goto Lb
                goto Lc
            Lb:
                r2 = 0
            Lc:
                r0.f54891c = r2
                return
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                boolean r0 = r0.f54891c
                r1.writeInt(r0)
                return
        }
    }

    static {
            r0 = 16842912(0x10100a0, float:2.3694006E-38)
            int[] r0 = new int[]{r0}
            com.google.android.material.internal.CheckableImageButton.f54886g = r0
            return
    }

    public CheckableImageButton(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public CheckableImageButton(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969298(0x7f0402d2, float:1.7547274E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public CheckableImageButton(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r1 = 1
            r0.f54888e = r1
            r0.f54889f = r1
            com.google.android.material.internal.CheckableImageButton$a r1 = new com.google.android.material.internal.CheckableImageButton$a
            r1.<init>(r0)
            p468x2.E.k(r0, r1)
            return
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
            r0 = this;
            boolean r0 = r0.f54887d
            return r0
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int r2) {
            r1 = this;
            boolean r0 = r1.f54887d
            if (r0 == 0) goto L11
            int r2 = r2 + 1
            int[] r1 = super.onCreateDrawableState(r2)
            int[] r2 = com.google.android.material.internal.CheckableImageButton.f54886g
            int[] r1 = android.view.View.mergeDrawableStates(r1, r2)
            return r1
        L11:
            int[] r1 = super.onCreateDrawableState(r2)
            return r1
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.google.android.material.internal.CheckableImageButton.b
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r2)
            return
        L8:
            com.google.android.material.internal.CheckableImageButton$b r2 = (com.google.android.material.internal.CheckableImageButton.b) r2
            android.os.Parcelable r0 = r2.f4542a
            super.onRestoreInstanceState(r0)
            boolean r2 = r2.f54891c
            r1.setChecked(r2)
            return
    }

    @Override // android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r2 = this;
            android.os.Parcelable r0 = super.onSaveInstanceState()
            com.google.android.material.internal.CheckableImageButton$b r1 = new com.google.android.material.internal.CheckableImageButton$b
            r1.<init>(r0)
            boolean r2 = r2.f54887d
            r1.f54891c = r2
            return r1
    }

    public void setCheckable(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54888e
            if (r0 == r2) goto La
            r1.f54888e = r2
            r2 = 0
            r1.sendAccessibilityEvent(r2)
        La:
            return
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54888e
            if (r0 == 0) goto L12
            boolean r0 = r1.f54887d
            if (r0 == r2) goto L12
            r1.f54887d = r2
            r1.refreshDrawableState()
            r2 = 2048(0x800, float:2.87E-42)
            r1.sendAccessibilityEvent(r2)
        L12:
            return
    }

    public void setPressable(boolean r1) {
            r0 = this;
            r0.f54889f = r1
            return
    }

    @Override // android.view.View
    public void setPressed(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54889f
            if (r0 == 0) goto L7
            super.setPressed(r2)
        L7:
            return
    }

    @Override // android.widget.Checkable
    public final void toggle() {
            r1 = this;
            boolean r0 = r1.f54887d
            r0 = r0 ^ 1
            r1.setChecked(r0)
            return
    }
}
