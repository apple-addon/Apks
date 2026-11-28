package p904v;

import android.content.AsyncQueryHandler;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.playback.model.GetTracksResponseConstants;

/* JADX INFO: renamed from: v.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23610b extends AbstractC9138H<Integer> {

    /* JADX INFO: renamed from: d */
    public static final Uri f78847d = new Uri.Builder().scheme(GetTracksResponseConstants.RESPONSE_KEY_CONTENT).authority("androidx.car.app.connection").build();

    /* JADX INFO: renamed from: a */
    public final Context f78848a;

    /* JADX INFO: renamed from: b */
    public final c f78849b;

    /* JADX INFO: renamed from: c */
    public final b f78850c = new b();

    /* JADX INFO: renamed from: v.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m29964a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
            context.registerReceiver(broadcastReceiver, intentFilter, 2);
        }
    }

    /* JADX INFO: renamed from: v.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Uri uri = C23610b.f78847d;
            C23610b.this.f78849b.startQuery(42, null, uri, new String[]{"CarConnectionState"}, null, null, null);
        }
    }

    /* JADX INFO: renamed from: v.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AsyncQueryHandler {
        public c(ContentResolver contentResolver) {
            super(contentResolver);
        }

        @Override // android.content.AsyncQueryHandler
        public final void onQueryComplete(int i10, Object obj, Cursor cursor) {
            C23610b c23610b = C23610b.this;
            if (cursor == null) {
                c23610b.postValue(0);
                return;
            }
            int columnIndex = cursor.getColumnIndex("CarConnectionState");
            if (columnIndex < 0) {
                c23610b.postValue(0);
            } else if (cursor.moveToNext()) {
                c23610b.postValue(Integer.valueOf(cursor.getInt(columnIndex)));
            } else {
                c23610b.postValue(0);
            }
        }
    }

    public C23610b(Context context) {
        this.f78848a = context;
        this.f78849b = new c(context.getContentResolver());
    }

    @Override // androidx.lifecycle.AbstractC9138H
    public final void onActive() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i10 = Build.VERSION.SDK_INT;
        b bVar = this.f78850c;
        Context context = this.f78848a;
        if (i10 >= 33) {
            a.m29964a(context, bVar, intentFilter);
        } else {
            context.registerReceiver(bVar, intentFilter);
        }
        this.f78849b.startQuery(42, null, f78847d, new String[]{"CarConnectionState"}, null, null, null);
    }

    @Override // androidx.lifecycle.AbstractC9138H
    public final void onInactive() {
        this.f78848a.unregisterReceiver(this.f78850c);
        this.f78849b.cancelOperation(42);
    }
}
