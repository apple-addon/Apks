package p424uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements androidx.appcompat.view.menu.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p424uf.g f76958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f76959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76960c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<uf.h.a> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p365rf.o f76962b;

        /* JADX INFO: renamed from: uf.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0840a implements android.os.Parcelable.Creator<uf.h.a> {
            @Override // android.os.Parcelable.Creator
            public final uf.h.a createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    uf.h$a r1 = new uf.h$a
                    r1.<init>()
                    int r0 = r2.readInt()
                    r1.f76961a = r0
                    java.lang.Class<uf.h$a> r0 = uf.h.a.class
                    java.lang.ClassLoader r0 = r0.getClassLoader()
                    android.os.Parcelable r2 = r2.readParcelable(r0)
                    rf.o r2 = (p365rf.o) r2
                    r1.f76962b = r2
                    return r1
            }

            @Override // android.os.Parcelable.Creator
            public final uf.h.a[] newArray(int r1) {
                    r0 = this;
                    uf.h$a[] r0 = new uf.h.a[r1]
                    return r0
            }
        }

        static {
                uf.h$a$a r0 = new uf.h$a$a
                r0.<init>()
                uf.h.a.CREATOR = r0
                return
        }

        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                int r2 = r0.f76961a
                r1.writeInt(r2)
                rf.o r0 = r0.f76962b
                r2 = 0
                r1.writeParcelable(r0, r2)
                return
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(androidx.appcompat.view.menu.f r1, boolean r2) {
            r0 = this;
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean e(androidx.appcompat.view.menu.h r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(android.os.Parcelable r8) {
            r7 = this;
            boolean r0 = r8 instanceof uf.h.a
            if (r0 == 0) goto L9e
            uf.g r0 = r7.f76958a
            uf.h$a r8 = (uf.h.a) r8
            int r1 = r8.f76961a
            androidx.appcompat.view.menu.f r2 = r0.f76953j0
            java.util.ArrayList<androidx.appcompat.view.menu.h> r2 = r2.f29434f
            int r2 = r2.size()
            r3 = 0
            r4 = r3
        L14:
            if (r4 >= r2) goto L2e
            androidx.appcompat.view.menu.f r5 = r0.f76953j0
            android.view.MenuItem r5 = r5.getItem(r4)
            int r6 = r5.getItemId()
            if (r1 != r6) goto L2b
            r0.f76947g = r1
            r0.f76949h = r4
            r0 = 1
            r5.setChecked(r0)
            goto L2e
        L2b:
            int r4 = r4 + 1
            goto L14
        L2e:
            uf.g r0 = r7.f76958a
            android.content.Context r0 = r0.getContext()
            rf.o r8 = r8.f76962b
            android.util.SparseArray r1 = new android.util.SparseArray
            int r2 = r8.size()
            r1.<init>(r2)
            r2 = r3
        L40:
            int r4 = r8.size()
            if (r2 >= r4) goto L5f
            int r4 = r8.keyAt(r2)
            java.lang.Object r5 = r8.valueAt(r2)
            Ze.b$a r5 = (Ze.b.a) r5
            if (r5 == 0) goto L58
            Ze.a r6 = new Ze.a
            r6.<init>(r0, r5)
            goto L59
        L58:
            r6 = 0
        L59:
            r1.put(r4, r6)
            int r2 = r2 + 1
            goto L40
        L5f:
            uf.g r7 = r7.f76958a
            r7.getClass()
            r8 = r3
        L65:
            int r0 = r1.size()
            android.util.SparseArray<Ze.a> r2 = r7.f76932U
            if (r8 >= r0) goto L83
            int r0 = r1.keyAt(r8)
            int r4 = r2.indexOfKey(r0)
            if (r4 >= 0) goto L80
            java.lang.Object r4 = r1.get(r0)
            Ze.a r4 = (Ze.a) r4
            r2.append(r0, r4)
        L80:
            int r8 = r8 + 1
            goto L65
        L83:
            uf.d[] r7 = r7.f76945f
            if (r7 == 0) goto L9e
            int r8 = r7.length
        L88:
            if (r3 >= r8) goto L9e
            r0 = r7[r3]
            int r1 = r0.getId()
            java.lang.Object r1 = r2.get(r1)
            Ze.a r1 = (Ze.a) r1
            if (r1 == 0) goto L9b
            r0.setBadge(r1)
        L9b:
            int r3 = r3 + 1
            goto L88
        L9e:
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean g(androidx.appcompat.view.menu.m r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final int getId() {
            r0 = this;
            int r0 = r0.f76960c
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final android.os.Parcelable h() {
            r5 = this;
            uf.h$a r0 = new uf.h$a
            r0.<init>()
            uf.g r1 = r5.f76958a
            int r1 = r1.getSelectedItemId()
            r0.f76961a = r1
            uf.g r5 = r5.f76958a
            android.util.SparseArray r5 = r5.getBadgeDrawables()
            rf.o r1 = new rf.o
            r1.<init>()
            r2 = 0
        L19:
            int r3 = r5.size()
            if (r2 >= r3) goto L37
            int r3 = r5.keyAt(r2)
            java.lang.Object r4 = r5.valueAt(r2)
            Ze.a r4 = (Ze.a) r4
            if (r4 == 0) goto L30
            Ze.b r4 = r4.f28336e
            Ze.b$a r4 = r4.f28344a
            goto L31
        L30:
            r4 = 0
        L31:
            r1.put(r3, r4)
            int r2 = r2 + 1
            goto L19
        L37:
            r0.f76962b = r1
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean i(androidx.appcompat.view.menu.h r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final void j(boolean r7) {
            r6 = this;
            boolean r0 = r6.f76959b
            if (r0 == 0) goto L6
            goto L97
        L6:
            if (r7 == 0) goto Le
            uf.g r6 = r6.f76958a
            r6.b()
            return
        Le:
            uf.g r6 = r6.f76958a
            androidx.appcompat.view.menu.f r7 = r6.f76953j0
            if (r7 == 0) goto L97
            uf.d[] r0 = r6.f76945f
            if (r0 != 0) goto L1a
            goto L97
        L1a:
            java.util.ArrayList<androidx.appcompat.view.menu.h> r7 = r7.f29434f
            int r7 = r7.size()
            uf.d[] r0 = r6.f76945f
            int r0 = r0.length
            if (r7 == r0) goto L29
            r6.b()
            return
        L29:
            int r0 = r6.f76947g
            r1 = 0
            r2 = r1
        L2d:
            if (r2 >= r7) goto L46
            androidx.appcompat.view.menu.f r3 = r6.f76953j0
            android.view.MenuItem r3 = r3.getItem(r2)
            boolean r4 = r3.isChecked()
            if (r4 == 0) goto L43
            int r3 = r3.getItemId()
            r6.f76947g = r3
            r6.f76949h = r2
        L43:
            int r2 = r2 + 1
            goto L2d
        L46:
            int r2 = r6.f76947g
            if (r0 == r2) goto L51
            v5.b r0 = r6.f76935a
            if (r0 == 0) goto L51
            p433v5.t.a(r6, r0)
        L51:
            int r0 = r6.f76943e
            androidx.appcompat.view.menu.f r2 = r6.f76953j0
            java.util.ArrayList r2 = r2.l()
            int r2 = r2.size()
            r3 = -1
            r4 = 1
            if (r0 != r3) goto L65
            r0 = 3
            if (r2 <= r0) goto L69
            goto L67
        L65:
            if (r0 != 0) goto L69
        L67:
            r0 = r4
            goto L6a
        L69:
            r0 = r1
        L6a:
            r2 = r1
        L6b:
            if (r2 >= r7) goto L97
            uf.h r3 = r6.f76951i0
            r3.f76959b = r4
            uf.d[] r3 = r6.f76945f
            r3 = r3[r2]
            int r5 = r6.f76943e
            r3.setLabelVisibilityMode(r5)
            uf.d[] r3 = r6.f76945f
            r3 = r3[r2]
            r3.setShifting(r0)
            uf.d[] r3 = r6.f76945f
            r3 = r3[r2]
            androidx.appcompat.view.menu.f r5 = r6.f76953j0
            android.view.MenuItem r5 = r5.getItem(r2)
            androidx.appcompat.view.menu.h r5 = (androidx.appcompat.view.menu.h) r5
            r3.c(r5)
            uf.h r3 = r6.f76951i0
            r3.f76959b = r1
            int r2 = r2 + 1
            goto L6b
        L97:
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean k() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final void l(android.content.Context r1, androidx.appcompat.view.menu.f r2) {
            r0 = this;
            uf.g r0 = r0.f76958a
            r0.f76953j0 = r2
            return
    }
}
