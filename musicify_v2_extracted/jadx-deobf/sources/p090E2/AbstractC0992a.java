package p090E2;

import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import p118F9.C1357c;
import p821q.ViewOnClickListenerC21689Q;

/* JADX INFO: renamed from: E2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0992a extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: a */
    public boolean f3167a;

    /* JADX INFO: renamed from: b */
    public boolean f3168b;

    /* JADX INFO: renamed from: c */
    public Cursor f3169c;

    /* JADX INFO: renamed from: d */
    public int f3170d;

    /* JADX INFO: renamed from: e */
    public a f3171e;

    /* JADX INFO: renamed from: f */
    public b f3172f;

    /* JADX INFO: renamed from: g */
    public C0993b f3173g;

    /* JADX INFO: renamed from: E2.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends ContentObserver {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewOnClickListenerC21689Q f3174a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewOnClickListenerC21689Q viewOnClickListenerC21689Q) {
            super(new Handler());
            this.f3174a = viewOnClickListenerC21689Q;
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z10) {
            Cursor cursor;
            ViewOnClickListenerC21689Q viewOnClickListenerC21689Q = this.f3174a;
            if (!viewOnClickListenerC21689Q.f3168b || (cursor = viewOnClickListenerC21689Q.f3169c) == null || cursor.isClosed()) {
                return;
            }
            viewOnClickListenerC21689Q.f3167a = viewOnClickListenerC21689Q.f3169c.requery();
        }
    }

    /* JADX INFO: renamed from: E2.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends DataSetObserver {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewOnClickListenerC21689Q f3175a;

        public b(ViewOnClickListenerC21689Q viewOnClickListenerC21689Q) {
            this.f3175a = viewOnClickListenerC21689Q;
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            ViewOnClickListenerC21689Q viewOnClickListenerC21689Q = this.f3175a;
            viewOnClickListenerC21689Q.f3167a = true;
            viewOnClickListenerC21689Q.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            ViewOnClickListenerC21689Q viewOnClickListenerC21689Q = this.f3175a;
            viewOnClickListenerC21689Q.f3167a = false;
            viewOnClickListenerC21689Q.notifyDataSetInvalidated();
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo1711b(View view, Cursor cursor);

    /* JADX INFO: renamed from: c */
    public void mo1712c(Cursor cursor) {
        Cursor cursor2 = this.f3169c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                a aVar = this.f3171e;
                if (aVar != null) {
                    cursor2.unregisterContentObserver(aVar);
                }
                b bVar = this.f3172f;
                if (bVar != null) {
                    cursor2.unregisterDataSetObserver(bVar);
                }
            }
            this.f3169c = cursor;
            if (cursor != null) {
                a aVar2 = this.f3171e;
                if (aVar2 != null) {
                    cursor.registerContentObserver(aVar2);
                }
                b bVar2 = this.f3172f;
                if (bVar2 != null) {
                    cursor.registerDataSetObserver(bVar2);
                }
                this.f3170d = cursor.getColumnIndexOrThrow("_id");
                this.f3167a = true;
                notifyDataSetChanged();
            } else {
                this.f3170d = -1;
                this.f3167a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract String mo1713d(Cursor cursor);

    /* JADX INFO: renamed from: e */
    public abstract View mo1714e(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f3167a || (cursor = this.f3169c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f3167a) {
            return null;
        }
        this.f3169c.moveToPosition(i10);
        if (view == null) {
            AbstractC0994c abstractC0994c = (AbstractC0994c) this;
            view = abstractC0994c.f3179k.inflate(abstractC0994c.f3178j, viewGroup, false);
        }
        mo1711b(view, this.f3169c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f3173g == null) {
            C0993b c0993b = new C0993b();
            c0993b.f3176a = this;
            this.f3173g = c0993b;
        }
        return this.f3173g;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i10) {
        Cursor cursor;
        if (!this.f3167a || (cursor = this.f3169c) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.f3169c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        Cursor cursor;
        if (this.f3167a && (cursor = this.f3169c) != null && cursor.moveToPosition(i10)) {
            return this.f3169c.getLong(this.f3170d);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f3167a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f3169c.moveToPosition(i10)) {
            throw new IllegalStateException(C1357c.m2282a(i10, "couldn't move cursor to position "));
        }
        if (view == null) {
            view = mo1714e(viewGroup);
        }
        mo1711b(view, this.f3169c);
        return view;
    }
}
