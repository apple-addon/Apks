package p330q;

import E2.c;
import J3.C;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends c implements View.OnClickListener {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ int f68755Z = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final WeakHashMap<String, Drawable.ConstantState> f68756H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f68757L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f68758M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public ColorStateList f68759Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f68760T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f68761U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f68762V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f68763W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f68764X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f68765Y;
    public final SearchView l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final SearchableInfo f68766x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Context f68767y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f68768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f68769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f68770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f68771d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f68772e;

        public a(View view) {
            this.f68768a = (TextView) view.findViewById(R.id.text1);
            this.f68769b = (TextView) view.findViewById(R.id.text2);
            this.f68770c = (ImageView) view.findViewById(R.id.icon1);
            this.f68771d = (ImageView) view.findViewById(R.id.icon2);
            this.f68772e = (ImageView) view.findViewById(com.apple.android.music.R.id.edit_query);
        }
    }

    public Q(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        int suggestionRowLayout = searchView.getSuggestionRowLayout();
        this.f3163b = true;
        this.f3164c = null;
        this.f3162a = false;
        this.f3165d = -1;
        this.f3166e = new E2.a.C0033a(this);
        this.f3167f = new E2.a.b(this);
        this.f3173j = suggestionRowLayout;
        this.f3172h = suggestionRowLayout;
        this.f3174k = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f68758M = 1;
        this.f68760T = -1;
        this.f68761U = -1;
        this.f68762V = -1;
        this.f68763W = -1;
        this.f68764X = -1;
        this.f68765Y = -1;
        this.l = searchView;
        this.f68766x = searchableInfo;
        this.f68757L = searchView.getSuggestionCommitIconResId();
        this.f68767y = context;
        this.f68756H = weakHashMap;
    }

    public static String i(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // E2.a
    public final void b(View view, Cursor cursor) {
        Drawable drawableG;
        CharSequence charSequenceI;
        a aVar = (a) view.getTag();
        int i10 = this.f68765Y;
        int i11 = i10 != -1 ? cursor.getInt(i10) : 0;
        TextView textView = aVar.f68768a;
        if (textView != null) {
            String strI = i(cursor, this.f68760T);
            textView.setText(strI);
            if (TextUtils.isEmpty(strI)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
        Context context = this.f68767y;
        TextView textView2 = aVar.f68769b;
        if (textView2 != null) {
            String strI2 = i(cursor, this.f68762V);
            if (strI2 != null) {
                if (this.f68759Q == null) {
                    TypedValue typedValue = new TypedValue();
                    context.getTheme().resolveAttribute(com.apple.android.music.R.attr.textColorSearchUrl, typedValue, true);
                    this.f68759Q = context.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(strI2);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f68759Q, null), 0, strI2.length(), 33);
                charSequenceI = spannableString;
            } else {
                charSequenceI = i(cursor, this.f68761U);
            }
            if (TextUtils.isEmpty(charSequenceI)) {
                if (textView != null) {
                    textView.setSingleLine(false);
                    textView.setMaxLines(2);
                }
            } else if (textView != null) {
                textView.setSingleLine(true);
                textView.setMaxLines(1);
            }
            textView2.setText(charSequenceI);
            if (TextUtils.isEmpty(charSequenceI)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
            }
        }
        ImageView imageView = aVar.f68770c;
        if (imageView != null) {
            int i12 = this.f68763W;
            if (i12 == -1) {
                drawableG = null;
            } else {
                drawableG = g(cursor.getString(i12));
                if (drawableG == null) {
                    ComponentName searchActivity = this.f68766x.getSearchActivity();
                    String strFlattenToShortString = searchActivity.flattenToShortString();
                    WeakHashMap<String, Drawable.ConstantState> weakHashMap = this.f68756H;
                    if (weakHashMap.containsKey(strFlattenToShortString)) {
                        Drawable.ConstantState constantState = weakHashMap.get(strFlattenToShortString);
                        drawableG = constantState == null ? null : constantState.newDrawable(context.getResources());
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        try {
                            ActivityInfo activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            int iconResource = activityInfo.getIconResource();
                            if (iconResource != 0) {
                                Drawable drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                                if (drawable == null) {
                                    searchActivity.flattenToShortString();
                                    drawableG = null;
                                } else {
                                    drawableG = drawable;
                                }
                            } else {
                                drawableG = null;
                            }
                        } catch (PackageManager.NameNotFoundException e10) {
                            e10.toString();
                        }
                        weakHashMap.put(strFlattenToShortString, drawableG == null ? null : drawableG.getConstantState());
                    }
                    if (drawableG == null) {
                        drawableG = context.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView.setImageDrawable(drawableG);
            if (drawableG == null) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                drawableG.setVisible(false, false);
                drawableG.setVisible(true, false);
            }
        }
        ImageView imageView2 = aVar.f68771d;
        if (imageView2 != null) {
            int i13 = this.f68764X;
            Drawable drawableG2 = i13 == -1 ? null : g(cursor.getString(i13));
            imageView2.setImageDrawable(drawableG2);
            if (drawableG2 == null) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                drawableG2.setVisible(false, false);
                drawableG2.setVisible(true, false);
            }
        }
        int i14 = this.f68758M;
        ImageView imageView3 = aVar.f68772e;
        if (i14 != 2 && (i14 != 1 || (i11 & 1) == 0)) {
            imageView3.setVisibility(8);
            return;
        }
        imageView3.setVisibility(0);
        imageView3.setTag(textView.getText());
        imageView3.setOnClickListener(this);
    }

    @Override // E2.a
    public final void c(Cursor cursor) {
        try {
            super.c(cursor);
            if (cursor != null) {
                this.f68760T = cursor.getColumnIndex("suggest_text_1");
                this.f68761U = cursor.getColumnIndex("suggest_text_2");
                this.f68762V = cursor.getColumnIndex("suggest_text_2_url");
                this.f68763W = cursor.getColumnIndex("suggest_icon_1");
                this.f68764X = cursor.getColumnIndex("suggest_icon_2");
                this.f68765Y = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception unused) {
        }
    }

    @Override // E2.a
    public final String d(Cursor cursor) {
        String strI;
        String strI2;
        if (cursor == null) {
            return null;
        }
        String strI3 = i(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strI3 != null) {
            return strI3;
        }
        SearchableInfo searchableInfo = this.f68766x;
        if (searchableInfo.shouldRewriteQueryFromData() && (strI2 = i(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strI2;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (strI = i(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strI;
    }

    @Override // E2.a
    public final View e(ViewGroup viewGroup) {
        View viewInflate = this.f3174k.inflate(this.f3172h, viewGroup, false);
        viewInflate.setTag(new a(viewInflate));
        ((ImageView) viewInflate.findViewById(com.apple.android.music.R.id.edit_query)).setImageResource(this.f68757L);
        return viewInflate;
    }

    public final Drawable f(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException(C.e(uri, "No authority: "));
        }
        try {
            Resources resourcesForApplication = this.f68767y.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException(C.e(uri, "No path: "));
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException(C.e(uri, "Single path segment is not a resource ID: "));
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException(C.e(uri, "More than two path segments: "));
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException(C.e(uri, "No resource found for: "));
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException(C.e(uri, "No package found for authority: "));
        }
    }

    public final Drawable g(String str) {
        WeakHashMap<String, Drawable.ConstantState> weakHashMap = this.f68756H;
        Context context = this.f68767y;
        Drawable drawableF = null;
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
                            drawableF = f(uri);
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
                            drawableF = drawableCreateFromStream;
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
                if (drawableF != null) {
                    weakHashMap.put(str, drawableF.getConstantState());
                }
            }
        }
        return drawableF;
    }

    @Override // E2.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            View viewInflate = this.f3174k.inflate(this.f3173j, viewGroup, false);
            if (viewInflate != null) {
                ((a) viewInflate.getTag()).f68768a.setText(e10.toString());
            }
            return viewInflate;
        }
    }

    @Override // E2.a, android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            View viewE = e(viewGroup);
            ((a) viewE.getTag()).f68768a.setText(e10.toString());
            return viewE;
        }
    }

    public final Cursor h(SearchableInfo searchableInfo, String str) {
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
        return this.f68767y.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.f3164c;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f3164c;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.l.q((CharSequence) tag);
        }
    }
}
