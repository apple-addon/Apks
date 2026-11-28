package p821q;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import p090E2.AbstractC0992a;
import p090E2.AbstractC0994c;
import p195J3.C2448C;

/* JADX INFO: renamed from: q.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC21689Q extends AbstractC0994c implements View.OnClickListener {

    /* JADX INFO: renamed from: Z */
    public static final /* synthetic */ int f70449Z = 0;

    /* JADX INFO: renamed from: H */
    public final WeakHashMap<String, Drawable.ConstantState> f70450H;

    /* JADX INFO: renamed from: L */
    public final int f70451L;

    /* JADX INFO: renamed from: M */
    public int f70452M;

    /* JADX INFO: renamed from: Q */
    public ColorStateList f70453Q;

    /* JADX INFO: renamed from: T */
    public int f70454T;

    /* JADX INFO: renamed from: U */
    public int f70455U;

    /* JADX INFO: renamed from: V */
    public int f70456V;

    /* JADX INFO: renamed from: W */
    public int f70457W;

    /* JADX INFO: renamed from: X */
    public int f70458X;

    /* JADX INFO: renamed from: Y */
    public int f70459Y;

    /* JADX INFO: renamed from: l */
    public final SearchView f70460l;

    /* JADX INFO: renamed from: x */
    public final SearchableInfo f70461x;

    /* JADX INFO: renamed from: y */
    public final Context f70462y;

    /* JADX INFO: renamed from: q.Q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final TextView f70463a;

        /* JADX INFO: renamed from: b */
        public final TextView f70464b;

        /* JADX INFO: renamed from: c */
        public final ImageView f70465c;

        /* JADX INFO: renamed from: d */
        public final ImageView f70466d;

        /* JADX INFO: renamed from: e */
        public final ImageView f70467e;

        public a(View view) {
            this.f70463a = (TextView) view.findViewById(R.id.text1);
            this.f70464b = (TextView) view.findViewById(R.id.text2);
            this.f70465c = (ImageView) view.findViewById(R.id.icon1);
            this.f70466d = (ImageView) view.findViewById(R.id.icon2);
            this.f70467e = (ImageView) view.findViewById(com.apple.android.music.R.id.edit_query);
        }
    }

    public ViewOnClickListenerC21689Q(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        int suggestionRowLayout = searchView.getSuggestionRowLayout();
        this.f3168b = true;
        this.f3169c = null;
        this.f3167a = false;
        this.f3170d = -1;
        this.f3171e = new AbstractC0992a.a(this);
        this.f3172f = new AbstractC0992a.b(this);
        this.f3178j = suggestionRowLayout;
        this.f3177h = suggestionRowLayout;
        this.f3179k = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f70452M = 1;
        this.f70454T = -1;
        this.f70455U = -1;
        this.f70456V = -1;
        this.f70457W = -1;
        this.f70458X = -1;
        this.f70459Y = -1;
        this.f70460l = searchView;
        this.f70461x = searchableInfo;
        this.f70451L = searchView.getSuggestionCommitIconResId();
        this.f70462y = context;
        this.f70450H = weakHashMap;
    }

    /* JADX INFO: renamed from: i */
    public static String m28369i(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p090E2.AbstractC0992a
    /* JADX INFO: renamed from: b */
    public final void mo1711b(View view, Cursor cursor) {
        Drawable drawableM28371g;
        CharSequence charSequenceM28369i;
        a aVar = (a) view.getTag();
        int i10 = this.f70459Y;
        int i11 = i10 != -1 ? cursor.getInt(i10) : 0;
        TextView textView = aVar.f70463a;
        if (textView != null) {
            String strM28369i = m28369i(cursor, this.f70454T);
            textView.setText(strM28369i);
            if (TextUtils.isEmpty(strM28369i)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
        Context context = this.f70462y;
        TextView textView2 = aVar.f70464b;
        if (textView2 != null) {
            String strM28369i2 = m28369i(cursor, this.f70456V);
            if (strM28369i2 != null) {
                if (this.f70453Q == null) {
                    TypedValue typedValue = new TypedValue();
                    context.getTheme().resolveAttribute(com.apple.android.music.R.attr.textColorSearchUrl, typedValue, true);
                    this.f70453Q = context.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(strM28369i2);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f70453Q, null), 0, strM28369i2.length(), 33);
                charSequenceM28369i = spannableString;
            } else {
                charSequenceM28369i = m28369i(cursor, this.f70455U);
            }
            if (TextUtils.isEmpty(charSequenceM28369i)) {
                if (textView != null) {
                    textView.setSingleLine(false);
                    textView.setMaxLines(2);
                }
            } else if (textView != null) {
                textView.setSingleLine(true);
                textView.setMaxLines(1);
            }
            textView2.setText(charSequenceM28369i);
            if (TextUtils.isEmpty(charSequenceM28369i)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
            }
        }
        ImageView imageView = aVar.f70465c;
        if (imageView != null) {
            int i12 = this.f70457W;
            if (i12 == -1) {
                drawableM28371g = null;
            } else {
                drawableM28371g = m28371g(cursor.getString(i12));
                if (drawableM28371g == null) {
                    ComponentName searchActivity = this.f70461x.getSearchActivity();
                    String strFlattenToShortString = searchActivity.flattenToShortString();
                    WeakHashMap<String, Drawable.ConstantState> weakHashMap = this.f70450H;
                    if (weakHashMap.containsKey(strFlattenToShortString)) {
                        Drawable.ConstantState constantState = weakHashMap.get(strFlattenToShortString);
                        drawableM28371g = constantState == null ? null : constantState.newDrawable(context.getResources());
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        try {
                            ActivityInfo activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            int iconResource = activityInfo.getIconResource();
                            if (iconResource != 0) {
                                Drawable drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                                if (drawable == null) {
                                    searchActivity.flattenToShortString();
                                    drawableM28371g = null;
                                } else {
                                    drawableM28371g = drawable;
                                }
                            } else {
                                drawableM28371g = null;
                            }
                        } catch (PackageManager.NameNotFoundException e10) {
                            e10.toString();
                        }
                        weakHashMap.put(strFlattenToShortString, drawableM28371g == null ? null : drawableM28371g.getConstantState());
                    }
                    if (drawableM28371g == null) {
                        drawableM28371g = context.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView.setImageDrawable(drawableM28371g);
            if (drawableM28371g == null) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                drawableM28371g.setVisible(false, false);
                drawableM28371g.setVisible(true, false);
            }
        }
        ImageView imageView2 = aVar.f70466d;
        if (imageView2 != null) {
            int i13 = this.f70458X;
            Drawable drawableM28371g2 = i13 == -1 ? null : m28371g(cursor.getString(i13));
            imageView2.setImageDrawable(drawableM28371g2);
            if (drawableM28371g2 == null) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                drawableM28371g2.setVisible(false, false);
                drawableM28371g2.setVisible(true, false);
            }
        }
        int i14 = this.f70452M;
        ImageView imageView3 = aVar.f70467e;
        if (i14 != 2 && (i14 != 1 || (i11 & 1) == 0)) {
            imageView3.setVisibility(8);
            return;
        }
        imageView3.setVisibility(0);
        imageView3.setTag(textView.getText());
        imageView3.setOnClickListener(this);
    }

    @Override // p090E2.AbstractC0992a
    /* JADX INFO: renamed from: c */
    public final void mo1712c(Cursor cursor) {
        try {
            super.mo1712c(cursor);
            if (cursor != null) {
                this.f70454T = cursor.getColumnIndex("suggest_text_1");
                this.f70455U = cursor.getColumnIndex("suggest_text_2");
                this.f70456V = cursor.getColumnIndex("suggest_text_2_url");
                this.f70457W = cursor.getColumnIndex("suggest_icon_1");
                this.f70458X = cursor.getColumnIndex("suggest_icon_2");
                this.f70459Y = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception unused) {
        }
    }

    @Override // p090E2.AbstractC0992a
    /* JADX INFO: renamed from: d */
    public final String mo1713d(Cursor cursor) {
        String strM28369i;
        String strM28369i2;
        if (cursor == null) {
            return null;
        }
        String strM28369i3 = m28369i(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strM28369i3 != null) {
            return strM28369i3;
        }
        SearchableInfo searchableInfo = this.f70461x;
        if (searchableInfo.shouldRewriteQueryFromData() && (strM28369i2 = m28369i(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strM28369i2;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (strM28369i = m28369i(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strM28369i;
    }

    @Override // p090E2.AbstractC0992a
    /* JADX INFO: renamed from: e */
    public final View mo1714e(ViewGroup viewGroup) {
        View viewInflate = this.f3179k.inflate(this.f3177h, viewGroup, false);
        viewInflate.setTag(new a(viewInflate));
        ((ImageView) viewInflate.findViewById(com.apple.android.music.R.id.edit_query)).setImageResource(this.f70451L);
        return viewInflate;
    }

    /* JADX INFO: renamed from: f */
    public final Drawable m28370f(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException(C2448C.m3856e(uri, "No authority: "));
        }
        try {
            Resources resourcesForApplication = this.f70462y.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException(C2448C.m3856e(uri, "No path: "));
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException(C2448C.m3856e(uri, "Single path segment is not a resource ID: "));
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException(C2448C.m3856e(uri, "More than two path segments: "));
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException(C2448C.m3856e(uri, "No resource found for: "));
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException(C2448C.m3856e(uri, "No package found for authority: "));
        }
    }

    /* JADX INFO: renamed from: g */
    public final Drawable m28371g(String str) {
        WeakHashMap<String, Drawable.ConstantState> weakHashMap = this.f70450H;
        Context context = this.f70462y;
        Drawable drawableM28370f = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int i10 = Integer.parseInt(str);
                String str2 = "android.resource://" + context.getPackageName() + "/" + i10;
                Drawable.ConstantState constantState = weakHashMap.get(str2);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Drawable drawable = context.getDrawable(i10);
                if (drawable != null) {
                    weakHashMap.put(str2, drawable.getConstantState());
                }
                return drawable;
            } catch (Resources.NotFoundException unused) {
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = weakHashMap.get(str);
                Drawable drawableNewDrawable2 = constantState2 == null ? null : constantState2.newDrawable();
                if (drawableNewDrawable2 != null) {
                    return drawableNewDrawable2;
                }
                Uri uri = Uri.parse(str);
                try {
                    if ("android.resource".equals(uri.getScheme())) {
                        try {
                            drawableM28370f = m28370f(uri);
                        } catch (Resources.NotFoundException unused3) {
                            throw new FileNotFoundException("Resource does not exist: " + uri);
                        }
                    } else {
                        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new FileNotFoundException("Failed to open " + uri);
                        }
                        try {
                            Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException unused4) {
                                uri.toString();
                            }
                            drawableM28370f = drawableCreateFromStream;
                        } catch (Throwable th2) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException unused5) {
                                uri.toString();
                            }
                            throw th2;
                        }
                    }
                } catch (FileNotFoundException e10) {
                    Objects.toString(uri);
                    e10.getMessage();
                }
                if (drawableM28370f != null) {
                    weakHashMap.put(str, drawableM28370f.getConstantState());
                }
            }
        }
        return drawableM28370f;
    }

    @Override // p090E2.AbstractC0992a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            View viewInflate = this.f3179k.inflate(this.f3178j, viewGroup, false);
            if (viewInflate != null) {
                ((a) viewInflate.getTag()).f70463a.setText(e10.toString());
            }
            return viewInflate;
        }
    }

    @Override // p090E2.AbstractC0992a, android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            View viewMo1714e = mo1714e(viewGroup);
            ((a) viewMo1714e.getTag()).f70463a.setText(e10.toString());
            return viewMo1714e;
        }
    }

    /* JADX INFO: renamed from: h */
    public final Cursor m28372h(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme(GetTracksResponseConstants.RESPONSE_KEY_CONTENT).authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        builderFragment.appendQueryParameter("limit", String.valueOf(50));
        return this.f70462y.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.f3169c;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f3169c;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f70460l.m11307q((CharSequence) tag);
        }
    }
}
