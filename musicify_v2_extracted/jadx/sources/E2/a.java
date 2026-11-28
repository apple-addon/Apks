package E2;

import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import p330q.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Cursor f3164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0033a f3166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f3167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public E2.b f3168g;

    /* JADX INFO: renamed from: E2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0033a extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q f3169a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0033a(Q q2) {
            super(new Handler());
            this.f3169a = q2;
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z10) {
            Cursor cursor;
            Q q2 = this.f3169a;
            if (!q2.f3163b || (cursor = q2.f3164c) == null || cursor.isClosed()) {
                return;
            }
            q2.f3162a = q2.f3164c.requery();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends DataSetObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q f3170a;

        public b(Q q2) {
            this.f3170a = q2;
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            Q q2 = this.f3170a;
            q2.f3162a = true;
            q2.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            Q q2 = this.f3170a;
            q2.f3162a = false;
            q2.notifyDataSetInvalidated();
        }
    }

    public abstract void b(View view, Cursor cursor);

    public void c(Cursor cursor) {
        Cursor cursor2 = this.f3164c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C0033a c0033a = this.f3166e;
                if (c0033a != null) {
                    cursor2.unregisterContentObserver(c0033a);
                }
                b bVar = this.f3167f;
                if (bVar != null) {
                    cursor2.unregisterDataSetObserver(bVar);
                }
            }
            this.f3164c = cursor;
            if (cursor != null) {
                C0033a c0033a2 = this.f3166e;
                if (c0033a2 != null) {
                    cursor.registerContentObserver(c0033a2);
                }
                b bVar2 = this.f3167f;
                if (bVar2 != null) {
                    cursor.registerDataSetObserver(bVar2);
                }
                this.f3165d = cursor.getColumnIndexOrThrow("_id");
                this.f3162a = true;
                notifyDataSetChanged();
            } else {
                this.f3165d = -1;
                this.f3162a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String d(Cursor cursor);

    public abstract View e(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f3162a || (cursor = this.f3164c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f3162a) {
            return null;
        }
        this.f3164c.moveToPosition(i10);
        if (view == null) {
            c cVar = (c) this;
            view = cVar.f3174k.inflate(cVar.f3173j, viewGroup, false);
        }
        b(view, this.f3164c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f3168g == null) {
            E2.b bVar = new E2.b();
            bVar.f3171a = this;
            this.f3168g = bVar;
        }
        return this.f3168g;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i10) {
        Cursor cursor;
        if (!this.f3162a || (cursor = this.f3164c) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.f3164c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        Cursor cursor;
        if (this.f3162a && (cursor = this.f3164c) != null && cursor.moveToPosition(i10)) {
            return this.f3164c.getLong(this.f3165d);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f3162a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f3164c.moveToPosition(i10)) {
            throw new IllegalStateException(F9.c.a(i10, "couldn't move cursor to position "));
        }
        if (view == null) {
            view = e(viewGroup);
        }
        b(view, this.f3164c);
        return view;
    }
}
