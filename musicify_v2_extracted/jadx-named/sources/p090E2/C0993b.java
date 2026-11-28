package p090E2;

import android.database.Cursor;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;
import p821q.ViewOnClickListenerC21689Q;

/* JADX INFO: renamed from: E2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0993b extends Filter {

    /* JADX INFO: renamed from: a */
    public AbstractC0992a f3176a;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return ((ViewOnClickListenerC21689Q) this.f3176a).mo1713d((Cursor) obj);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        String string;
        Cursor cursorM28372h;
        ViewOnClickListenerC21689Q viewOnClickListenerC21689Q = (ViewOnClickListenerC21689Q) this.f3176a;
        if (charSequence == null) {
            string = "";
        } else {
            viewOnClickListenerC21689Q.getClass();
            string = charSequence.toString();
        }
        SearchView searchView = viewOnClickListenerC21689Q.f70460l;
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                cursorM28372h = viewOnClickListenerC21689Q.m28372h(viewOnClickListenerC21689Q.f70461x, string);
                if (cursorM28372h != null) {
                    cursorM28372h.getCount();
                } else {
                    cursorM28372h = null;
                }
            } catch (RuntimeException unused) {
            }
        } else {
            cursorM28372h = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorM28372h != null) {
            filterResults.count = cursorM28372h.getCount();
            filterResults.values = cursorM28372h;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        AbstractC0992a abstractC0992a = this.f3176a;
        Cursor cursor = abstractC0992a.f3169c;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((ViewOnClickListenerC21689Q) abstractC0992a).mo1712c((Cursor) obj);
    }
}
