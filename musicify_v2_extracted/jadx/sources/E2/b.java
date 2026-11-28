package E2;

import android.database.Cursor;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;
import p330q.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Filter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f3171a;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return ((Q) this.f3171a).d((Cursor) obj);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        String string;
        Cursor cursorH;
        Q q2 = (Q) this.f3171a;
        if (charSequence == null) {
            string = "";
        } else {
            q2.getClass();
            string = charSequence.toString();
        }
        SearchView searchView = q2.l;
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                cursorH = q2.h(q2.f68766x, string);
                if (cursorH != null) {
                    cursorH.getCount();
                } else {
                    cursorH = null;
                }
            } catch (RuntimeException unused) {
            }
        } else {
            cursorH = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorH != null) {
            filterResults.count = cursorH.getCount();
            filterResults.values = cursorH;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        a aVar = this.f3171a;
        Cursor cursor = aVar.f3164c;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((Q) aVar).c((Cursor) obj);
    }
}
