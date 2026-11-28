package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ChoosePictureActivity extends com.apple.android.music.common.activity.BaseActivity {

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final /* synthetic */ int f41188d1 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public android.net.Uri f41189S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public com.apple.android.music.common.views.PanningZoomView f41190T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public android.graphics.Bitmap f41191U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public android.view.View f41192V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public int f41193W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f41194X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public boolean f41195Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public android.net.Uri f41196Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public boolean f41197a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public com.apple.android.music.common.activity.ChoosePictureActivity.b f41198b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final com.apple.android.music.common.activity.ChoosePictureActivity.a f41199c1;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.os.AsyncTask<android.net.Uri, java.lang.Void, android.graphics.Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.ChoosePictureActivity f41200a;

        public a(com.apple.android.music.common.activity.ChoosePictureActivity r1) {
                r0 = this;
                r0.f41200a = r1
                r0.<init>()
                return
        }

        @Override // android.os.AsyncTask
        public final android.graphics.Bitmap doInBackground(android.net.Uri[] r12) {
                r11 = this;
                android.net.Uri[] r12 = (android.net.Uri[]) r12
                java.io.File r0 = new java.io.File
                r1 = 0
                r2 = r12[r1]
                java.lang.String r2 = r2.getPath()
                r0.<init>(r2)
                android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options
                r2.<init>()
                r3 = 1
                r2.inJustDecodeBounds = r3
                android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
                r2.inPreferredConfig = r4
                java.lang.String r4 = r0.getAbsolutePath()
                android.graphics.BitmapFactory.decodeFile(r4, r2)
                com.apple.android.music.common.activity.ChoosePictureActivity r11 = r11.f41200a
                android.view.View r4 = r11.f41192V0
                int r4 = r4.getWidth()
                android.view.View r11 = r11.f41192V0
                int r11 = r11.getHeight()
                int r11 = com.apple.android.music.common.activity.ChoosePictureActivity.Y0(r2, r4, r11)
                r2.inSampleSize = r11
                r2.inJustDecodeBounds = r1
                java.lang.String r11 = r0.getAbsolutePath()
                android.graphics.Bitmap r11 = android.graphics.BitmapFactory.decodeFile(r11, r2)
                r4 = r11
            L40:
                if (r4 != 0) goto L59
                int r11 = r2.outHeight
                int r11 = r11 / 2
                int r4 = r2.outWidth
                int r4 = r4 / 2
                int r11 = com.apple.android.music.common.activity.ChoosePictureActivity.Y0(r2, r4, r11)
                r2.inSampleSize = r11
                java.lang.String r11 = r0.getAbsolutePath()
                android.graphics.Bitmap r4 = android.graphics.BitmapFactory.decodeFile(r11, r2)
                goto L40
            L59:
                r11 = r12[r1]
                java.lang.String r11 = r11.getPath()
                java.io.File r12 = new java.io.File     // Catch: java.lang.Exception -> L87
                r12.<init>(r11)     // Catch: java.lang.Exception -> L87
                android.media.ExifInterface r11 = new android.media.ExifInterface     // Catch: java.lang.Exception -> L87
                java.lang.String r12 = r12.getAbsolutePath()     // Catch: java.lang.Exception -> L87
                r11.<init>(r12)     // Catch: java.lang.Exception -> L87
                java.lang.String r12 = "Orientation"
                int r11 = r11.getAttributeInt(r12, r3)     // Catch: java.lang.Exception -> L87
                r12 = 3
                if (r11 == r12) goto L84
                r12 = 6
                if (r11 == r12) goto L81
                r12 = 8
                if (r11 == r12) goto L7e
                goto L8c
            L7e:
                r1 = 270(0x10e, float:3.78E-43)
                goto L8c
            L81:
                r1 = 90
                goto L8c
            L84:
                r1 = 180(0xb4, float:2.52E-43)
                goto L8c
            L87:
                r0 = move-exception
                r11 = r0
                r11.printStackTrace()
            L8c:
                if (r1 <= 0) goto La6
                android.graphics.Matrix r9 = new android.graphics.Matrix
                r9.<init>()
                float r11 = (float) r1
                r9.postRotate(r11)
                int r7 = r4.getWidth()
                int r8 = r4.getHeight()
                r6 = 0
                r10 = 1
                r5 = 0
                android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r4, r5, r6, r7, r8, r9, r10)
            La6:
                return r4
        }

        @Override // android.os.AsyncTask
        public final void onCancelled() {
                r0 = this;
                com.apple.android.music.common.activity.ChoosePictureActivity r0 = r0.f41200a
                android.graphics.Bitmap r0 = r0.f41191U0
                r0.recycle()
                return
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(android.graphics.Bitmap r8) {
                r7 = this;
                android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
                com.apple.android.music.common.activity.ChoosePictureActivity r7 = r7.f41200a
                r7.f41191U0 = r8
                int r0 = r7.f41193W0
                r1 = 2
                r2 = 1
                if (r0 != 0) goto Le
                r0 = r2
                goto Lf
            Le:
                r0 = r1
            Lf:
                com.apple.android.music.common.views.PanningZoomView r3 = r7.f41190T0
                android.graphics.drawable.BitmapDrawable r4 = new android.graphics.drawable.BitmapDrawable
                android.content.res.Resources r5 = r7.getResources()
                r4.<init>(r5, r8)
                r3.f42429d0 = r0
                int r0 = r4.getIntrinsicWidth()
                r3.f42432f = r0
                int r0 = r4.getIntrinsicHeight()
                r3.f42434g = r0
                r3.f42424b = r4
                int r5 = r3.f42432f
                r6 = 0
                r4.setBounds(r6, r6, r5, r0)
                android.view.ScaleGestureDetector r0 = new android.view.ScaleGestureDetector
                com.apple.android.music.common.views.PanningZoomView$a r4 = new com.apple.android.music.common.views.PanningZoomView$a
                r4.<init>(r3)
                android.content.Context r5 = r3.f42422a
                r0.<init>(r5, r4)
                r3.l = r0
                r3.requestLayout()
                android.view.View r0 = r7.f41192V0
                if (r0 == 0) goto Lcc
                int r3 = r7.f41193W0
                if (r3 != 0) goto L52
                int r0 = r0.getWidth()
                int r0 = r0 * 210
                int r0 = r0 / 254
                goto L56
            L52:
                int r0 = r0.getWidth()
            L56:
                int r3 = r7.f41193W0
                if (r3 != 0) goto L65
                android.view.View r3 = r7.f41192V0
                int r3 = r3.getHeight()
                int r3 = r3 * 210
                int r3 = r3 / 254
                goto L6b
            L65:
                android.view.View r3 = r7.f41192V0
                int r3 = r3.getHeight()
            L6b:
                int r4 = r8.getWidth()
                int r8 = r8.getHeight()
                if (r4 < r0) goto L92
                if (r8 >= r3) goto L78
                goto L92
            L78:
                com.apple.android.music.common.views.PanningZoomView r8 = r7.f41190T0
                android.view.View r1 = r7.f41192V0
                float r1 = r1.getX()
                android.view.View r4 = r7.f41192V0
                float r4 = r4.getY()
                r8.f42417Q = r0
                r8.f42418T = r3
                r8.f42415L = r1
                r8.f42416M = r4
                r8.requestLayout()
                goto Lcc
            L92:
                com.apple.android.music.common.views.PanningZoomView r8 = r7.f41190T0
                android.view.View r4 = r7.f41192V0
                float r4 = r4.getX()
                android.view.View r5 = r7.f41192V0
                float r5 = r5.getY()
                r8.f42417Q = r0
                r8.f42418T = r3
                r8.f42415L = r4
                r8.f42416M = r5
                r8.f42427c0 = r2
                r8.c()
                r8.d()
                int r0 = r8.f42419U
                float r0 = (float) r0
                float[] r3 = r8.f42431e0
                r3[r1] = r0
                int r0 = r8.f42421W
                float r0 = (float) r0
                r1 = 5
                r3[r1] = r0
                float r0 = r8.f42448x
                r3[r6] = r0
                r1 = 4
                r3[r1] = r0
                android.graphics.Matrix r0 = r8.f42433f0
                r0.setValues(r3)
                r8.invalidate()
            Lcc:
                r7.f41197a1 = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends android.os.AsyncTask<java.lang.Void, java.lang.Void, java.io.File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.common.activity.ChoosePictureActivity f41201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.graphics.Rect f41202b;

        public final java.io.File a(android.graphics.Bitmap r5) {
                r4 = this;
                com.apple.android.music.common.activity.ChoosePictureActivity r4 = r4.f41201a
                java.io.File r0 = r4.getExternalCacheDir()
                if (r0 == 0) goto Ld
                java.io.File r4 = r4.getExternalCacheDir()
                goto L11
            Ld:
                java.io.File r4 = r4.getCacheDir()
            L11:
                java.io.File r0 = new java.io.File
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "photo_upload"
                r1.<init>(r2)
                java.util.Date r2 = new java.util.Date
                r2.<init>()
                long r2 = r2.getTime()
                r1.append(r2)
                java.lang.String r2 = ".png"
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r4, r1)
                java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L45 java.io.FileNotFoundException -> L47
                r4.<init>(r0)     // Catch: java.io.IOException -> L45 java.io.FileNotFoundException -> L47
                android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.io.IOException -> L45 java.io.FileNotFoundException -> L47
                r2 = 90
                r5.compress(r1, r2, r4)     // Catch: java.io.IOException -> L45 java.io.FileNotFoundException -> L47
                r4.flush()     // Catch: java.io.IOException -> L45 java.io.FileNotFoundException -> L47
                r4.close()     // Catch: java.io.IOException -> L45 java.io.FileNotFoundException -> L47
                return r0
            L45:
                r4 = move-exception
                goto L49
            L47:
                r4 = move-exception
                goto L4d
            L49:
                r4.printStackTrace()
                goto L50
            L4d:
                r4.printStackTrace()
            L50:
                return r0
        }

        @Override // android.os.AsyncTask
        public final java.io.File doInBackground(java.lang.Void[] r8) {
                r7 = this;
                java.lang.Void[] r8 = (java.lang.Void[]) r8
                com.apple.android.music.common.activity.ChoosePictureActivity r8 = r7.f41201a
                android.graphics.Bitmap r0 = r8.f41191U0
                android.graphics.Rect r1 = r7.f41202b
                r2 = r1
                int r1 = r2.left
                r3 = r2
                int r2 = r3.top
                r4 = r3
                int r3 = r4.width()
                int r4 = r4.height()
                r5 = 0
                r6 = 0
                android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r1, r2, r3, r4, r5, r6)
                android.content.res.Resources r8 = r8.getResources()
                r1 = 2131166478(0x7f07050e, float:1.7947202E38)
                float r8 = r8.getDimension(r1)
                int r1 = r0.getWidth()
                int r2 = r0.getHeight()
                float r3 = (float) r1
                int r4 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
                if (r4 > 0) goto L43
                float r4 = (float) r2
                int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r4 <= 0) goto L3b
                goto L43
            L3b:
                java.io.File r7 = r7.a(r0)
                r0.recycle()
                return r7
            L43:
                if (r1 <= r2) goto L47
                float r8 = r8 / r3
                goto L49
            L47:
                float r1 = (float) r2
                float r8 = r8 / r1
            L49:
                float r3 = r3 * r8
                int r1 = (int) r3
                float r2 = (float) r2
                float r2 = r2 * r8
                int r8 = (int) r2
                r2 = 0
                android.graphics.Bitmap r8 = android.graphics.Bitmap.createScaledBitmap(r0, r1, r8, r2)
                java.io.File r7 = r7.a(r8)
                r0.recycle()
                r8.recycle()
                return r7
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(java.io.File r3) {
                r2 = this;
                java.io.File r3 = (java.io.File) r3
                boolean r0 = r2.isCancelled()
                if (r0 == 0) goto L9
                return
            L9:
                com.apple.android.music.common.activity.ChoosePictureActivity r2 = r2.f41201a
                int r0 = com.apple.android.music.common.activity.ChoosePictureActivity.f41188d1
                r2.getClass()
                android.net.Uri r3 = android.net.Uri.fromFile(r3)
                r2.f41196Z0 = r3
                r3 = 0
                r2.f41195Y0 = r3
                android.content.Intent r3 = new android.content.Intent
                r3.<init>()
                java.lang.String r0 = "image/*"
                r3.setType(r0)
                android.net.Uri r0 = r2.f41196Z0
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "imageUri"
                r3.putExtra(r1, r0)
                r0 = -1
                r2.setResult(r0, r3)
                android.graphics.Bitmap r3 = r2.f41191U0
                r3.recycle()
                r2.finish()
                return
        }
    }

    public ChoosePictureActivity() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.common.activity.ChoosePictureActivity$a r0 = new com.apple.android.music.common.activity.ChoosePictureActivity$a
            r0.<init>(r1)
            r1.f41199c1 = r0
            return
    }

    public static int Y0(android.graphics.BitmapFactory.Options r3, int r4, int r5) {
            int r0 = r3.outHeight
            int r3 = r3.outWidth
            r1 = 1
            if (r0 > r5) goto Lb
            if (r3 <= r4) goto La
            goto Lb
        La:
            return r1
        Lb:
            int r0 = r0 / 2
            int r3 = r3 / 2
        Lf:
            int r2 = r0 / r1
            if (r2 <= r5) goto L1a
            int r2 = r3 / r1
            if (r2 <= r4) goto L1a
            int r1 = r1 * 2
            goto Lf
        L1a:
            return r1
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r6) {
            r5 = this;
            super.onCreate(r6)
            r0 = 2131558971(0x7f0d023b, float:1.8743273E38)
            r5.setContentView(r0)
            java.lang.String r0 = "Image"
            java.lang.String r1 = "save"
            java.lang.String r2 = "Mode"
            r3 = 1
            if (r6 != 0) goto L37
            android.content.Intent r6 = r5.getIntent()
            android.os.Bundle r6 = r6.getExtras()
            if (r6 == 0) goto L33
            int r2 = r6.getInt(r2, r3)
            r5.f41193W0 = r2
            boolean r1 = r6.getBoolean(r1, r3)
            r5.f41195Y0 = r1
            java.lang.String r6 = r6.getString(r0)
            android.net.Uri r6 = android.net.Uri.parse(r6)
            r5.f41189S0 = r6
            goto L4d
        L33:
            r5.finish()
            return
        L37:
            int r2 = r6.getInt(r2, r3)
            r5.f41193W0 = r2
            boolean r1 = r6.getBoolean(r1, r3)
            r5.f41195Y0 = r1
            java.lang.String r6 = r6.getString(r0)
            android.net.Uri r6 = android.net.Uri.parse(r6)
            r5.f41189S0 = r6
        L4d:
            r6 = 2131362827(0x7f0a040b, float:1.8345446E38)
            android.view.View r6 = r5.findViewById(r6)
            com.apple.android.music.common.views.Loader r6 = (com.apple.android.music.common.views.Loader) r6
            r5.f41194X0 = r6
            r6 = 2131362396(0x7f0a025c, float:1.8344571E38)
            android.view.View r6 = r5.findViewById(r6)
            com.apple.android.music.common.views.PanningZoomView r6 = (com.apple.android.music.common.views.PanningZoomView) r6
            r5.f41190T0 = r6
            r6 = 2131364595(0x7f0a0af3, float:1.8349032E38)
            android.view.View r6 = r5.findViewById(r6)
            androidx.appcompat.widget.Toolbar r6 = (androidx.appcompat.widget.Toolbar) r6
            k.f r0 = r5.O()
            k.h r0 = (p212k.h) r0
            java.lang.Object r1 = r0.f61600k
            boolean r2 = r1 instanceof android.app.Activity
            if (r2 != 0) goto L79
            goto Lb3
        L79:
            r0.G()
            k.a r2 = r0.f61580L
            boolean r4 = r2 instanceof p212k.y
            if (r4 != 0) goto L101
            r4 = 0
            r0.f61581M = r4
            if (r2 == 0) goto L8a
            r2.h()
        L8a:
            r0.f61580L = r4
            if (r6 == 0) goto Lac
            k.v r2 = new k.v
            if (r1 == 0) goto L99
            android.app.Activity r1 = (android.app.Activity) r1
            java.lang.CharSequence r1 = r1.getTitle()
            goto L9b
        L99:
            java.lang.CharSequence r1 = r0.f61582Q
        L9b:
            k.h$h r4 = r0.f61616y
            r2.<init>(r6, r1, r4)
            r0.f61580L = r2
            k.h$h r1 = r0.f61616y
            k.v$e r2 = r2.f61675c
            r1.f61625b = r2
            r6.setBackInvokedCallbackEnabled(r3)
            goto Lb0
        Lac:
            k.h$h r6 = r0.f61616y
            r6.f61625b = r4
        Lb0:
            r0.h()
        Lb3:
            k.a r6 = r5.P()
            r6.m(r3)
            android.content.Intent r6 = r5.getIntent()
            if (r6 == 0) goto Lcc
            java.lang.String r0 = "titleOfPage"
            boolean r1 = r6.hasExtra(r0)
            if (r1 == 0) goto Lcc
            r6.getStringExtra(r0)
            goto Ld2
        Lcc:
            r6 = 2132018321(0x7f140491, float:1.9674945E38)
            r5.getString(r6)
        Ld2:
            int r6 = r5.f41193W0
            r0 = 0
            if (r6 == 0) goto Lf4
            r1 = 2
            if (r6 == r1) goto Le7
            r6 = 2131362394(0x7f0a025a, float:1.8344567E38)
            android.view.View r6 = r5.findViewById(r6)
            r5.f41192V0 = r6
            r6.setVisibility(r0)
            return
        Le7:
            r6 = 2131362393(0x7f0a0259, float:1.8344565E38)
            android.view.View r6 = r5.findViewById(r6)
            r5.f41192V0 = r6
            r6.setVisibility(r0)
            return
        Lf4:
            r6 = 2131362395(0x7f0a025b, float:1.834457E38)
            android.view.View r6 = r5.findViewById(r6)
            r5.f41192V0 = r6
            r6.setVisibility(r0)
            return
        L101:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead."
            r5.<init>(r6)
            throw r5
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onDestroy() {
            r2 = this;
            super.onDestroy()
            com.apple.android.music.common.activity.ChoosePictureActivity$b r0 = r2.f41198b1
            if (r0 == 0) goto L19
            com.apple.android.music.common.activity.ChoosePictureActivity$a r0 = r2.f41199c1
            r1 = 1
            r0.cancel(r1)
            com.apple.android.music.common.activity.ChoosePictureActivity$b r0 = r2.f41198b1
            r0.cancel(r1)
            com.apple.android.music.common.activity.ChoosePictureActivity$b r0 = r2.f41198b1
            r1 = 0
            r0.f41201a = r1
            r2.f41198b1 = r1
        L19:
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, android.app.Activity
    public final boolean onOptionsItemSelected(android.view.MenuItem r4) {
            r3 = this;
            int r0 = r4.getItemId()
            r1 = 2131363701(0x7f0a0775, float:1.8347218E38)
            if (r0 != r1) goto L3e
            com.apple.android.music.common.activity.ChoosePictureActivity$b r4 = r3.f41198b1
            r0 = 1
            if (r4 != 0) goto L3d
            boolean r4 = r3.f41197a1
            if (r4 != 0) goto L13
            goto L3d
        L13:
            com.apple.android.music.common.views.PanningZoomView r4 = r3.f41190T0
            r4.a(r0)
            com.apple.android.music.common.views.Loader r4 = r3.f41194X0
            r4.e(r0)
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            com.apple.android.music.common.views.PanningZoomView r1 = r3.f41190T0
            r1.b(r4)
            com.apple.android.music.common.views.PanningZoomView r1 = r3.f41190T0
            r2 = 0
            r1.setEnabled(r2)
            com.apple.android.music.common.activity.ChoosePictureActivity$b r1 = new com.apple.android.music.common.activity.ChoosePictureActivity$b
            r1.<init>()
            r1.f41201a = r3
            r1.f41202b = r4
            r3.f41198b1 = r1
            java.lang.Void[] r3 = new java.lang.Void[r2]
            r1.execute(r3)
        L3d:
            return r0
        L3e:
            boolean r3 = super.onOptionsItemSelected(r4)
            return r3
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onResume() {
            r2 = this;
            super.onResume()
            android.view.View r0 = r2.f41192V0
            com.apple.android.music.common.activity.A r1 = new com.apple.android.music.common.activity.A
            r1.<init>(r2)
            r0.post(r1)
            return
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            super.onSaveInstanceState(r3)
            java.lang.String r0 = "Mode"
            int r1 = r2.f41193W0
            r3.putInt(r0, r1)
            java.lang.String r0 = "save"
            boolean r1 = r2.f41195Y0
            r3.putBoolean(r0, r1)
            android.net.Uri r2 = r2.f41189S0
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "Image"
            r3.putString(r0, r2)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final int w0() {
            r0 = this;
            r0 = 2131689481(0x7f0f0009, float:1.9007979E38)
            return r0
    }
}
