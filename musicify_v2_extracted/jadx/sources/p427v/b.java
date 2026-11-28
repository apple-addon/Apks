package p427v;

import android.content.AsyncQueryHandler;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import androidx.lifecycle.H;
import com.apple.android.music.playback.model.GetTracksResponseConstants;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends H<Integer> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Uri f77091d = new Uri.Builder().scheme(GetTracksResponseConstants.RESPONSE_KEY_CONTENT).authority("androidx.car.app.connection").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f77092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f77093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0842b f77094c = new C0842b();

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
            context.registerReceiver(broadcastReceiver, intentFilter, 2);
        }
    }

    /* JADX INFO: renamed from: v.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0842b extends BroadcastReceiver {
        public C0842b() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Uri uri = b.f77091d;
            b.this.f77093b.startQuery(42, null, uri, new String[]{"CarConnectionState"}, null, null, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends AsyncQueryHandler {
        public c(ContentResolver contentResolver) {
            super(contentResolver);
        }

        @Override // android.content.AsyncQueryHandler
        public final void onQueryComplete(int i10, Object obj, Cursor cursor) {
            b bVar = b.this;
            if (cursor == null) {
                bVar.postValue(0);
                return;
            }
            int columnIndex = cursor.getColumnIndex("CarConnectionState");
            if (columnIndex < 0) {
                bVar.postValue(0);
            } else if (cursor.moveToNext()) {
                bVar.postValue(Integer.valueOf(cursor.getInt(columnIndex)));
            } else {
                bVar.postValue(0);
            }
        }
    }

    public b(Context context) {
        this.f77092a = context;
        this.f77093b = new c(context.getContentResolver());
    }

    @Override // androidx.lifecycle.H
    public final void onActive() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i10 = Build.VERSION.SDK_INT;
        C0842b c0842b = this.f77094c;
        Context context = this.f77092a;
        if (i10 >= 33) {
            a.a(context, c0842b, intentFilter);
        } else {
            context.registerReceiver(c0842b, intentFilter);
        }
        this.f77093b.startQuery(42, null, f77091d, new String[]{"CarConnectionState"}, null, null, null);
    }

    @Override // androidx.lifecycle.H
    public final void onInactive() {
        this.f77092a.unregisterReceiver(this.f77094c);
        this.f77093b.cancelOperation(42);
    }
}
