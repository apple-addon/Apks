package E2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends android.widget.BaseAdapter implements android.widget.Filterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.database.Cursor f3164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public E2.a.C0033a f3166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public E2.a.b f3167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public E2.b f3168g;

    /* JADX INFO: renamed from: E2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0033a extends android.database.ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p330q.Q f3169a;

        public C0033a(p330q.Q r1) {
                r0 = this;
                r0.f3169a = r1
                android.os.Handler r1 = new android.os.Handler
                r1.<init>()
                r0.<init>(r1)
                return
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean r1) {
                r0 = this;
                q.Q r0 = r0.f3169a
                boolean r1 = r0.f3163b
                if (r1 == 0) goto L18
                android.database.Cursor r1 = r0.f3164c
                if (r1 == 0) goto L18
                boolean r1 = r1.isClosed()
                if (r1 != 0) goto L18
                android.database.Cursor r1 = r0.f3164c
                boolean r1 = r1.requery()
                r0.f3162a = r1
            L18:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends android.database.DataSetObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p330q.Q f3170a;

        public b(p330q.Q r1) {
                r0 = this;
                r0.f3170a = r1
                r0.<init>()
                return
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
                r1 = this;
                q.Q r1 = r1.f3170a
                r0 = 1
                r1.f3162a = r0
                r1.notifyDataSetChanged()
                return
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
                r1 = this;
                q.Q r1 = r1.f3170a
                r0 = 0
                r1.f3162a = r0
                r1.notifyDataSetInvalidated()
                return
        }
    }

    public abstract void b(android.view.View r1, android.database.Cursor r2);

    public void c(android.database.Cursor r3) {
            r2 = this;
            android.database.Cursor r0 = r2.f3164c
            if (r3 != r0) goto L6
            r0 = 0
            goto L40
        L6:
            if (r0 == 0) goto L16
            E2.a$a r1 = r2.f3166e
            if (r1 == 0) goto Lf
            r0.unregisterContentObserver(r1)
        Lf:
            E2.a$b r1 = r2.f3167f
            if (r1 == 0) goto L16
            r0.unregisterDataSetObserver(r1)
        L16:
            r2.f3164c = r3
            if (r3 == 0) goto L37
            E2.a$a r1 = r2.f3166e
            if (r1 == 0) goto L21
            r3.registerContentObserver(r1)
        L21:
            E2.a$b r1 = r2.f3167f
            if (r1 == 0) goto L28
            r3.registerDataSetObserver(r1)
        L28:
            java.lang.String r1 = "_id"
            int r3 = r3.getColumnIndexOrThrow(r1)
            r2.f3165d = r3
            r3 = 1
            r2.f3162a = r3
            r2.notifyDataSetChanged()
            goto L40
        L37:
            r3 = -1
            r2.f3165d = r3
            r3 = 0
            r2.f3162a = r3
            r2.notifyDataSetInvalidated()
        L40:
            if (r0 == 0) goto L45
            r0.close()
        L45:
            return
    }

    public abstract java.lang.String d(android.database.Cursor r1);

    public abstract android.view.View e(android.view.ViewGroup r1);

    @Override // android.widget.Adapter
    public final int getCount() {
            r1 = this;
            boolean r0 = r1.f3162a
            if (r0 == 0) goto Ld
            android.database.Cursor r1 = r1.f3164c
            if (r1 == 0) goto Ld
            int r1 = r1.getCount()
            return r1
        Ld:
            r1 = 0
            return r1
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public android.view.View getDropDownView(int r2, android.view.View r3, android.view.ViewGroup r4) {
            r1 = this;
            boolean r0 = r1.f3162a
            if (r0 == 0) goto L1d
            android.database.Cursor r0 = r1.f3164c
            r0.moveToPosition(r2)
            if (r3 != 0) goto L17
            r2 = r1
            E2.c r2 = (E2.c) r2
            int r3 = r2.f3173j
            r0 = 0
            android.view.LayoutInflater r2 = r2.f3174k
            android.view.View r3 = r2.inflate(r3, r4, r0)
        L17:
            android.database.Cursor r2 = r1.f3164c
            r1.b(r3, r2)
            return r3
        L1d:
            r1 = 0
            return r1
    }

    @Override // android.widget.Filterable
    public final android.widget.Filter getFilter() {
            r1 = this;
            E2.b r0 = r1.f3168g
            if (r0 != 0) goto Ld
            E2.b r0 = new E2.b
            r0.<init>()
            r0.f3171a = r1
            r1.f3168g = r0
        Ld:
            E2.b r1 = r1.f3168g
            return r1
    }

    @Override // android.widget.Adapter
    public final java.lang.Object getItem(int r2) {
            r1 = this;
            boolean r0 = r1.f3162a
            if (r0 == 0) goto Le
            android.database.Cursor r0 = r1.f3164c
            if (r0 == 0) goto Le
            r0.moveToPosition(r2)
            android.database.Cursor r1 = r1.f3164c
            return r1
        Le:
            r1 = 0
            return r1
    }

    @Override // android.widget.Adapter
    public final long getItemId(int r4) {
            r3 = this;
            boolean r0 = r3.f3162a
            r1 = 0
            if (r0 == 0) goto L19
            android.database.Cursor r0 = r3.f3164c
            if (r0 == 0) goto L19
            boolean r4 = r0.moveToPosition(r4)
            if (r4 == 0) goto L19
            android.database.Cursor r4 = r3.f3164c
            int r3 = r3.f3165d
            long r3 = r4.getLong(r3)
            return r3
        L19:
            return r1
    }

    @Override // android.widget.Adapter
    public android.view.View getView(int r2, android.view.View r3, android.view.ViewGroup r4) {
            r1 = this;
            boolean r0 = r1.f3162a
            if (r0 == 0) goto L24
            android.database.Cursor r0 = r1.f3164c
            boolean r0 = r0.moveToPosition(r2)
            if (r0 == 0) goto L18
            if (r3 != 0) goto L12
            android.view.View r3 = r1.e(r4)
        L12:
            android.database.Cursor r2 = r1.f3164c
            r1.b(r3, r2)
            return r3
        L18:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r3 = "couldn't move cursor to position "
            java.lang.String r2 = F9.c.a(r2, r3)
            r1.<init>(r2)
            throw r1
        L24:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "this should only be called when the cursor is valid"
            r1.<init>(r2)
            throw r1
    }
}
