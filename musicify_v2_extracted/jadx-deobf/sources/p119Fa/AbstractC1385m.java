package p119Fa;

import android.content.Context;
import android.text.Html;
import android.widget.TextView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.MLArtworkObserver;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AirTime;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Snippet;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.search.fragments.viewpager.C14681F;
import com.apple.android.music.utils.C15501J;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15566i1;
import java.text.NumberFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p149Gj.C1708A;
import p195J3.C2495e;
import p195J3.C2505j;
import p240L7.C3479b;
import p579c8.AbstractC10157h;
import p658gc.C18715d;
import p709j7.EnumC19326a;
import p829q8.C21972G0;

/* JADX INFO: renamed from: Fa.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1385m extends AbstractC10157h<C1375c> {

    /* JADX INFO: renamed from: H */
    public int f4211H;

    /* JADX INFO: renamed from: L */
    public boolean f4212L;

    /* JADX INFO: renamed from: M */
    public boolean f4213M;

    /* JADX INFO: renamed from: Q */
    public float f4214Q;

    /* JADX INFO: renamed from: T */
    public boolean f4215T;

    /* JADX INFO: renamed from: U */
    public boolean f4216U;

    /* JADX INFO: renamed from: V */
    public boolean f4217V;

    /* JADX INFO: renamed from: x */
    public MediaEntity f4218x;

    /* JADX INFO: renamed from: y */
    public String f4219y;

    /* JADX WARN: Code duplicated, block: B:100:0x027c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0282  */
    /* JADX WARN: Code duplicated, block: B:103:0x0287  */
    /* JADX WARN: Code duplicated, block: B:106:0x0290  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:141:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:147:0x030d  */
    /* JADX WARN: Code duplicated, block: B:149:0x0313  */
    /* JADX WARN: Code duplicated, block: B:150:0x0319  */
    /* JADX WARN: Code duplicated, block: B:152:0x031f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0325  */
    /* JADX WARN: Code duplicated, block: B:155:0x032b  */
    /* JADX WARN: Code duplicated, block: B:157:0x0331  */
    /* JADX WARN: Code duplicated, block: B:158:0x0337  */
    /* JADX WARN: Code duplicated, block: B:160:0x033f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0345  */
    /* JADX WARN: Code duplicated, block: B:163:0x034b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0351  */
    /* JADX WARN: Code duplicated, block: B:166:0x0357  */
    /* JADX WARN: Code duplicated, block: B:167:0x035c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0378  */
    /* JADX WARN: Code duplicated, block: B:177:0x037e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0383  */
    /* JADX WARN: Code duplicated, block: B:188:0x039f  */
    /* JADX WARN: Code duplicated, block: B:200:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:203:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:205:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:206:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:232:0x0460  */
    /* JADX WARN: Code duplicated, block: B:241:0x0497  */
    /* JADX WARN: Code duplicated, block: B:242:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:259:0x0549  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:41:0x0117  */
    /* JADX WARN: Code duplicated, block: B:44:0x014d  */
    /* JADX WARN: Code duplicated, block: B:45:0x016b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0199  */
    /* JADX WARN: Code duplicated, block: B:49:0x019c  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:57:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:64:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:69:0x0202  */
    /* JADX WARN: Code duplicated, block: B:71:0x0208  */
    /* JADX WARN: Code duplicated, block: B:72:0x020e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0216  */
    /* JADX WARN: Code duplicated, block: B:76:0x021c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0221  */
    /* JADX WARN: Code duplicated, block: B:80:0x022a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0230  */
    /* JADX WARN: Code duplicated, block: B:83:0x0235  */
    /* JADX WARN: Code duplicated, block: B:86:0x023c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0241  */
    /* JADX WARN: Code duplicated, block: B:89:0x024c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0252  */
    /* JADX WARN: Code duplicated, block: B:92:0x0258  */
    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void mo2334i(C1375c holder) throws Exception {
        float imageAspectRatio;
        String imageUrl;
        Context context;
        Attributes attributes;
        Date startTime;
        String upperCase;
        Context context2;
        Integer numValueOf;
        Attributes attributes2;
        String handle;
        String strM5e;
        Attributes attributes3;
        Attributes attributes4;
        String streamingRadioSubType;
        Attributes attributes5;
        String artistName;
        Attributes attributes6;
        String stationProviderName;
        Attributes attributes7;
        Attributes attributes8;
        EditorialNotes editorialNotes;
        Attributes attributes9;
        String playlistType;
        Attributes attributes10;
        Attributes attributes11;
        String curatorSocialHandle;
        Attributes attributes12;
        String curatorName;
        Attributes attributes13;
        Attributes attributes14;
        Date releaseDate;
        int i10;
        Attributes attributes15;
        String artistName2;
        Attributes attributes16;
        int iM16312h;
        Meta meta;
        List<Snippet> snippets;
        List<Snippet> list;
        String text;
        AirTime airTime;
        Artwork artwork;
        String bgColor;
        C19981l.m26525g(holder, "holder");
        super.mo2334i(holder);
        MediaEntity mediaEntity = this.f4218x;
        Attributes attributes17 = mediaEntity.getAttributes();
        if (attributes17 != null && (artwork = attributes17.getArtwork()) != null && (bgColor = artwork.getBgColor()) != null) {
            holder.m2354g().setBackgroundColor(bgColor);
        }
        if (mo2384L()) {
            holder.m2353f().setVisibility(0);
        } else {
            holder.m2353f().setVisibility(4);
        }
        if (mediaEntity.getContentType() == 7) {
            holder.m2355h().setVisibility(8);
        } else {
            if (mediaEntity.getContentType() != 37 || ((imageUrl = mediaEntity.getImageUrl()) != null && !C1708A.m2860Q(imageUrl))) {
                holder.m2355h().setVisibility(0);
                holder.m2354g().setVisibility(0);
                holder.m2357j().setVisibility(8);
                CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
                if (collectionItemView != null) {
                    holder.m2354g().setAspectRatio(collectionItemView.getImageAspectRatio());
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                    DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView);
                    delegatingCollectionItemView.getLiveImageUrls().observe(this, new MLArtworkObserver(holder.m2354g(), delegatingCollectionItemView, EnumC19326a.CONSTRAINED_WIDTH));
                    delegatingCollectionItemView.notifyInitialImageUrl();
                }
                context = holder.m2352e().getContext();
                C19981l.m26524f(context, "getContext(...)");
                attributes = mediaEntity.getAttributes();
                if (attributes != null || (airTime = attributes.getAirTime()) == null) {
                    startTime = null;
                } else {
                    startTime = airTime.getStartTime();
                }
                if (startTime != null) {
                    upperCase = C15501J.m19355s(context, startTime, C15501J.a.MONTH_DAY_YEAR, null).toUpperCase(Locale.ROOT);
                    C19981l.m26524f(upperCase, "toUpperCase(...)");
                } else {
                    upperCase = null;
                }
                if (upperCase != null || upperCase.length() == 0) {
                    holder.m2352e().setVisibility(8);
                } else {
                    CustomTextView customTextViewM2352e = holder.m2352e();
                    C15564i c15564i = C15564i.f52666a;
                    customTextViewM2352e.setText(Html.fromHtml(upperCase, 0));
                    holder.m2352e().setVisibility(0);
                }
                C15566i1.m19451s(holder.m2360m(), mediaEntity.getTitle(), mediaEntity.isExplicit());
                CustomTextView customTextViewM2360m = holder.m2360m();
                C18715d c18715dM24829d = C18715d.m24829d();
                Context context3 = holder.m2360m().getContext();
                c18715dM24829d.getClass();
                C21972G0.m28628s(customTextViewM2360m, mediaEntity, !C18715d.m24828c(context3));
                if (this.f4216U) {
                    holder.m2360m().setTextColor((holder.m2360m().getCurrentTextColor() & 16777215) | 2130706432);
                    holder.m2351d().setEnabled(false);
                } else {
                    holder.m2351d().setEnabled(true);
                }
                context2 = holder.m2359l().getContext();
                C19981l.m26524f(context2, "getContext(...)");
                mediaEntity.getTitle();
                mediaEntity.getContentType();
                numValueOf = Integer.valueOf(mediaEntity.getContentType());
                if (numValueOf.intValue() != 6) {
                    strM5e = null;
                } else if (numValueOf.intValue() == 3) {
                    attributes14 = mediaEntity.getAttributes();
                    if (attributes14 != null) {
                        releaseDate = attributes14.getReleaseDate();
                    } else {
                        releaseDate = null;
                    }
                    if (releaseDate != null) {
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(releaseDate);
                        i10 = calendar.get(1);
                    } else {
                        i10 = 0;
                    }
                    if (i10 == 0) {
                        attributes16 = mediaEntity.getAttributes();
                        if (attributes16 != null) {
                            strM5e = attributes16.getArtistName();
                        } else {
                            strM5e = null;
                        }
                    } else {
                        NumberFormat numberFormat = NumberFormat.getInstance(Locale.getDefault());
                        numberFormat.setGroupingUsed(false);
                        attributes15 = mediaEntity.getAttributes();
                        if (attributes15 != null) {
                            artistName2 = attributes15.getArtistName();
                        } else {
                            artistName2 = null;
                        }
                        strM5e = context2.getString(R.string.profile_featured_movie_subtitle, artistName2, numberFormat.format(Integer.valueOf(i10)).toString());
                    }
                } else if (numValueOf.intValue() == 1) {
                    attributes13 = mediaEntity.getAttributes();
                    if (attributes13 != null) {
                        strM5e = attributes13.getArtistName();
                    } else {
                        strM5e = null;
                    }
                } else if (numValueOf.intValue() == 4) {
                    attributes9 = mediaEntity.getAttributes();
                    if (attributes9 != null) {
                        playlistType = attributes9.getPlaylistType();
                    } else {
                        playlistType = null;
                    }
                    if (C19981l.m26521c(playlistType, "user-shared")) {
                        attributes11 = mediaEntity.getAttributes();
                        if (attributes11 != null) {
                            curatorSocialHandle = attributes11.getCuratorSocialHandle();
                        } else {
                            curatorSocialHandle = null;
                        }
                        attributes12 = mediaEntity.getAttributes();
                        if (attributes12 != null) {
                            curatorName = attributes12.getCuratorName();
                        } else {
                            curatorName = null;
                        }
                        strM5e = C2505j.m3999e("@", curatorSocialHandle, "(", curatorName, ")");
                    } else {
                        attributes10 = mediaEntity.getAttributes();
                        if (attributes10 != null) {
                            strM5e = attributes10.getCuratorName();
                        } else {
                            strM5e = null;
                        }
                    }
                } else if (numValueOf.intValue() != 11 || numValueOf.intValue() == 12) {
                    strM5e = C14681F.a.m18885d(context2, mediaEntity);
                } else if (numValueOf.intValue() == 9) {
                    attributes4 = mediaEntity.getAttributes();
                    if (attributes4 != null) {
                        streamingRadioSubType = attributes4.getStreamingRadioSubType();
                    } else {
                        streamingRadioSubType = null;
                    }
                    if (C19981l.m26521c(streamingRadioSubType, RadioStation.EPISODE)) {
                        attributes8 = mediaEntity.getAttributes();
                        if (attributes8 != null || (editorialNotes = attributes8.getEditorialNotes()) == null) {
                            strM5e = null;
                        } else {
                            strM5e = editorialNotes.getStandard();
                        }
                    } else {
                        attributes5 = mediaEntity.getAttributes();
                        if (attributes5 != null) {
                            artistName = attributes5.getArtistName();
                        } else {
                            artistName = null;
                        }
                        if (artistName != null || C1708A.m2860Q(artistName)) {
                            attributes6 = mediaEntity.getAttributes();
                            if (attributes6 != null) {
                                stationProviderName = attributes6.getStationProviderName();
                            } else {
                                stationProviderName = null;
                            }
                            if (stationProviderName != null || stationProviderName.length() == 0) {
                                attributes7 = mediaEntity.getAttributes();
                                if (attributes7 != null) {
                                    strM5e = attributes7.getArtistName();
                                } else {
                                    strM5e = null;
                                }
                            } else {
                                Attributes attributes18 = mediaEntity.getAttributes();
                                if (attributes18 != null) {
                                    strM5e = attributes18.getStationProviderName();
                                } else {
                                    strM5e = null;
                                }
                            }
                        } else {
                            Attributes attributes19 = mediaEntity.getAttributes();
                            String stationProviderName2 = attributes19 != null ? attributes19.getStationProviderName() : null;
                            if (stationProviderName2 == null || C1708A.m2860Q(stationProviderName2)) {
                                attributes6 = mediaEntity.getAttributes();
                                if (attributes6 != null) {
                                    stationProviderName = attributes6.getStationProviderName();
                                } else {
                                    stationProviderName = null;
                                }
                                if (stationProviderName != null) {
                                    attributes7 = mediaEntity.getAttributes();
                                    if (attributes7 != null) {
                                        strM5e = attributes7.getArtistName();
                                    } else {
                                        strM5e = null;
                                    }
                                } else {
                                    attributes7 = mediaEntity.getAttributes();
                                    if (attributes7 != null) {
                                        strM5e = attributes7.getArtistName();
                                    } else {
                                        strM5e = null;
                                    }
                                }
                            } else {
                                Attributes attributes20 = mediaEntity.getAttributes();
                                String artistName3 = attributes20 != null ? attributes20.getArtistName() : null;
                                Attributes attributes21 = mediaEntity.getAttributes();
                                strM5e = C2495e.m3980a(artistName3, "/", attributes21 != null ? attributes21.getStationProviderName() : null);
                            }
                        }
                    }
                } else if (numValueOf.intValue() == 2) {
                    attributes3 = mediaEntity.getAttributes();
                    if (attributes3 != null) {
                        strM5e = attributes3.getArtistName();
                    } else {
                        strM5e = null;
                    }
                } else if (numValueOf.intValue() == 14) {
                    strM5e = C14681F.a.m18893l(context2, mediaEntity);
                } else if (numValueOf.intValue() == 33) {
                    strM5e = C14681F.a.m18889h(context2, mediaEntity);
                } else if (numValueOf.intValue() == 27) {
                    strM5e = C14681F.a.m18886e(context2, mediaEntity);
                } else if (numValueOf.intValue() == 30) {
                    strM5e = C14681F.a.m18887f(context2, mediaEntity);
                } else if (numValueOf.intValue() == 10 && numValueOf.intValue() != 15) {
                    if (numValueOf.intValue() == 37) {
                        attributes2 = mediaEntity.getAttributes();
                        if (attributes2 != null) {
                            handle = attributes2.getHandle();
                        } else {
                            handle = null;
                        }
                        if (handle == null && handle.length() != 0) {
                            Attributes attributes22 = mediaEntity.getAttributes();
                            strM5e = C0001b.m5e("@", attributes22 != null ? attributes22.getHandle() : null);
                        }
                    } else if (numValueOf.intValue() != 7 && numValueOf.intValue() != 45) {
                        mediaEntity.getContentType();
                        mediaEntity.getTitle();
                    }
                    strM5e = null;
                } else {
                    strM5e = null;
                }
                if (strM5e != null || C1708A.m2860Q(strM5e)) {
                    holder.m2359l().setVisibility(8);
                } else {
                    holder.m2359l().setVisibility(0);
                    TextView textViewM2359l = holder.m2359l();
                    C15564i c15564i2 = C15564i.f52666a;
                    textViewM2359l.setText(Html.fromHtml(strM5e, 0));
                }
                if (1 != mediaEntity.getContentType()) {
                    holder.m2358k().setVisibility(8);
                } else {
                    meta = mediaEntity.getMeta();
                    if (meta != null) {
                        snippets = meta.getSnippets();
                    } else {
                        snippets = null;
                    }
                    list = snippets;
                    if (list != null || list.isEmpty()) {
                        holder.m2358k().setVisibility(8);
                    } else {
                        Meta meta2 = mediaEntity.getMeta();
                        List<Snippet> snippets2 = meta2 != null ? meta2.getSnippets() : null;
                        List<Snippet> list2 = snippets2;
                        if (list2 == null || list2.isEmpty() || (text = snippets2.get(0).getText()) == null || C1708A.m2860Q(text)) {
                            holder.m2358k().setVisibility(8);
                        } else {
                            holder.m2358k().setVisibility(0);
                            CustomTextView customTextViewM2358k = holder.m2358k();
                            Context context4 = holder.m2358k().getContext();
                            C19981l.m26524f(context4, "getContext(...)");
                            CharSequence charSequenceM18882a = C14681F.a.m18882a(context4, snippets2.get(0).getText());
                            if (charSequenceM18882a == null) {
                                charSequenceM18882a = "";
                            }
                            customTextViewM2358k.setText(charSequenceM18882a);
                        }
                    }
                }
                if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2) && !mo2383K()) {
                    holder.m2350c().setVisibility(4);
                    holder.m2361n().setVisibility(0);
                    C12357a c12357a = C12357a.f44236a;
                    int i11 = this.f4211H;
                    c12357a.getClass();
                    iM16312h = C12357a.m16312h(i11);
                    if (iM16312h != 0) {
                        TintableImageView tintableImageViewM2361n = holder.m2361n();
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        tintableImageViewM2361n.setImageDrawable(AppleMusicApplication.C10541a.m15193a().getDrawable(iM16312h));
                        TintableImageView tintableImageViewM2361n2 = holder.m2361n();
                        C3479b c3479b = C3479b.f11759a;
                        Context context5 = holder.m2361n().getContext();
                        C19981l.m26524f(context5, "getContext(...)");
                        int i12 = this.f4211H;
                        c3479b.getClass();
                        tintableImageViewM2361n2.setContentDescription(C3479b.m5405a(context5, i12));
                        C3479b.m5406b(holder.m2361n());
                    } else {
                        holder.m2361n().setVisibility(4);
                    }
                } else {
                    holder.m2361n().setVisibility(8);
                }
                if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2) && mo2383K() && !this.f4216U) {
                    holder.m2351d().setVisibility(0);
                    holder.m2351d().setChecked(mo2386N());
                } else {
                    holder.m2351d().setVisibility(8);
                }
                if (mo2383K() && this.f4211H == 2) {
                    holder.m2361n().setVisibility(4);
                    holder.m2350c().setVisibility(0);
                    holder.m2350c().setDownloadProgress(this.f4214Q);
                    holder.m2350c().setContentDescription(TrackActionButton.m15877i(this.f4214Q, holder.m2350c().getContext()));
                } else {
                    holder.m2350c().setVisibility(8);
                }
                if ((mediaEntity.getContentType() != 1 || mediaEntity.getContentType() == 2 || mediaEntity.getContentType() == 30 || mediaEntity.getContentType() == 27 || mediaEntity.getContentType() == 14) && !mo2383K()) {
                    holder.m2356i().setVisibility(0);
                } else {
                    holder.m2356i().setVisibility(8);
                }
                holder.m2349b(imageAspectRatio, mo2385M());
            }
            holder.m2354g().setVisibility(8);
            holder.m2357j().setVisibility(0);
            holder.m2357j().setUserName(mediaEntity.getTitle());
        }
        imageAspectRatio = 1.0f;
        context = holder.m2352e().getContext();
        C19981l.m26524f(context, "getContext(...)");
        attributes = mediaEntity.getAttributes();
        if (attributes != null) {
            startTime = null;
        } else {
            startTime = null;
        }
        if (startTime != null) {
            upperCase = C15501J.m19355s(context, startTime, C15501J.a.MONTH_DAY_YEAR, null).toUpperCase(Locale.ROOT);
            C19981l.m26524f(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        if (upperCase != null) {
            holder.m2352e().setVisibility(8);
        } else {
            holder.m2352e().setVisibility(8);
        }
        C15566i1.m19451s(holder.m2360m(), mediaEntity.getTitle(), mediaEntity.isExplicit());
        CustomTextView customTextViewM2360m2 = holder.m2360m();
        C18715d c18715dM24829d2 = C18715d.m24829d();
        Context context6 = holder.m2360m().getContext();
        c18715dM24829d2.getClass();
        C21972G0.m28628s(customTextViewM2360m2, mediaEntity, !C18715d.m24828c(context6));
        if (this.f4216U) {
            holder.m2360m().setTextColor((holder.m2360m().getCurrentTextColor() & 16777215) | 2130706432);
            holder.m2351d().setEnabled(false);
        } else {
            holder.m2351d().setEnabled(true);
        }
        context2 = holder.m2359l().getContext();
        C19981l.m26524f(context2, "getContext(...)");
        mediaEntity.getTitle();
        mediaEntity.getContentType();
        numValueOf = Integer.valueOf(mediaEntity.getContentType());
        if (numValueOf.intValue() != 6) {
            strM5e = null;
        } else if (numValueOf.intValue() == 3) {
            attributes14 = mediaEntity.getAttributes();
            if (attributes14 != null) {
                releaseDate = attributes14.getReleaseDate();
            } else {
                releaseDate = null;
            }
            if (releaseDate != null) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTime(releaseDate);
                i10 = calendar2.get(1);
            } else {
                i10 = 0;
            }
            if (i10 == 0) {
                attributes16 = mediaEntity.getAttributes();
                if (attributes16 != null) {
                    strM5e = attributes16.getArtistName();
                } else {
                    strM5e = null;
                }
            } else {
                NumberFormat numberFormat2 = NumberFormat.getInstance(Locale.getDefault());
                numberFormat2.setGroupingUsed(false);
                attributes15 = mediaEntity.getAttributes();
                if (attributes15 != null) {
                    artistName2 = attributes15.getArtistName();
                } else {
                    artistName2 = null;
                }
                strM5e = context2.getString(R.string.profile_featured_movie_subtitle, artistName2, numberFormat2.format(Integer.valueOf(i10)).toString());
            }
        } else if (numValueOf.intValue() == 1) {
            attributes13 = mediaEntity.getAttributes();
            if (attributes13 != null) {
                strM5e = attributes13.getArtistName();
            } else {
                strM5e = null;
            }
        } else if (numValueOf.intValue() == 4) {
            attributes9 = mediaEntity.getAttributes();
            if (attributes9 != null) {
                playlistType = attributes9.getPlaylistType();
            } else {
                playlistType = null;
            }
            if (C19981l.m26521c(playlistType, "user-shared")) {
                attributes11 = mediaEntity.getAttributes();
                if (attributes11 != null) {
                    curatorSocialHandle = attributes11.getCuratorSocialHandle();
                } else {
                    curatorSocialHandle = null;
                }
                attributes12 = mediaEntity.getAttributes();
                if (attributes12 != null) {
                    curatorName = attributes12.getCuratorName();
                } else {
                    curatorName = null;
                }
                strM5e = C2505j.m3999e("@", curatorSocialHandle, "(", curatorName, ")");
            } else {
                attributes10 = mediaEntity.getAttributes();
                if (attributes10 != null) {
                    strM5e = attributes10.getCuratorName();
                } else {
                    strM5e = null;
                }
            }
        } else if (numValueOf.intValue() != 11) {
            strM5e = C14681F.a.m18885d(context2, mediaEntity);
        } else if (numValueOf.intValue() == 9) {
            attributes4 = mediaEntity.getAttributes();
            if (attributes4 != null) {
                streamingRadioSubType = attributes4.getStreamingRadioSubType();
            } else {
                streamingRadioSubType = null;
            }
            if (C19981l.m26521c(streamingRadioSubType, RadioStation.EPISODE)) {
                attributes8 = mediaEntity.getAttributes();
                if (attributes8 != null) {
                    strM5e = null;
                } else {
                    strM5e = null;
                }
            } else {
                attributes5 = mediaEntity.getAttributes();
                if (attributes5 != null) {
                    artistName = attributes5.getArtistName();
                } else {
                    artistName = null;
                }
                if (artistName != null) {
                    attributes6 = mediaEntity.getAttributes();
                    if (attributes6 != null) {
                        stationProviderName = attributes6.getStationProviderName();
                    } else {
                        stationProviderName = null;
                    }
                    if (stationProviderName != null) {
                        attributes7 = mediaEntity.getAttributes();
                        if (attributes7 != null) {
                            strM5e = attributes7.getArtistName();
                        } else {
                            strM5e = null;
                        }
                    } else {
                        attributes7 = mediaEntity.getAttributes();
                        if (attributes7 != null) {
                            strM5e = attributes7.getArtistName();
                        } else {
                            strM5e = null;
                        }
                    }
                } else {
                    attributes6 = mediaEntity.getAttributes();
                    if (attributes6 != null) {
                        stationProviderName = attributes6.getStationProviderName();
                    } else {
                        stationProviderName = null;
                    }
                    if (stationProviderName != null) {
                        attributes7 = mediaEntity.getAttributes();
                        if (attributes7 != null) {
                            strM5e = attributes7.getArtistName();
                        } else {
                            strM5e = null;
                        }
                    } else {
                        attributes7 = mediaEntity.getAttributes();
                        if (attributes7 != null) {
                            strM5e = attributes7.getArtistName();
                        } else {
                            strM5e = null;
                        }
                    }
                }
            }
        } else if (numValueOf.intValue() == 2) {
            attributes3 = mediaEntity.getAttributes();
            if (attributes3 != null) {
                strM5e = attributes3.getArtistName();
            } else {
                strM5e = null;
            }
        } else if (numValueOf.intValue() == 14) {
            strM5e = C14681F.a.m18893l(context2, mediaEntity);
        } else if (numValueOf.intValue() == 33) {
            strM5e = C14681F.a.m18889h(context2, mediaEntity);
        } else if (numValueOf.intValue() == 27) {
            strM5e = C14681F.a.m18886e(context2, mediaEntity);
        } else if (numValueOf.intValue() == 30) {
            strM5e = C14681F.a.m18887f(context2, mediaEntity);
        } else if (numValueOf.intValue() == 10) {
            strM5e = null;
        } else {
            if (numValueOf.intValue() == 37) {
                attributes2 = mediaEntity.getAttributes();
                if (attributes2 != null) {
                    handle = attributes2.getHandle();
                } else {
                    handle = null;
                }
                if (handle == null) {
                }
            } else if (numValueOf.intValue() != 7) {
                mediaEntity.getContentType();
                mediaEntity.getTitle();
            }
            strM5e = null;
        }
        if (strM5e != null) {
            holder.m2359l().setVisibility(8);
        } else {
            holder.m2359l().setVisibility(8);
        }
        if (1 != mediaEntity.getContentType()) {
            holder.m2358k().setVisibility(8);
        } else {
            meta = mediaEntity.getMeta();
            if (meta != null) {
                snippets = meta.getSnippets();
            } else {
                snippets = null;
            }
            list = snippets;
            if (list != null) {
                holder.m2358k().setVisibility(8);
            } else {
                holder.m2358k().setVisibility(8);
            }
        }
        if (mediaEntity.getContentType() != 1) {
            holder.m2350c().setVisibility(4);
            holder.m2361n().setVisibility(0);
            C12357a c12357a2 = C12357a.f44236a;
            int i13 = this.f4211H;
            c12357a2.getClass();
            iM16312h = C12357a.m16312h(i13);
            if (iM16312h != 0) {
                TintableImageView tintableImageViewM2361n3 = holder.m2361n();
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                tintableImageViewM2361n3.setImageDrawable(AppleMusicApplication.C10541a.m15193a().getDrawable(iM16312h));
                TintableImageView tintableImageViewM2361n4 = holder.m2361n();
                C3479b c3479b2 = C3479b.f11759a;
                Context context7 = holder.m2361n().getContext();
                C19981l.m26524f(context7, "getContext(...)");
                int i14 = this.f4211H;
                c3479b2.getClass();
                tintableImageViewM2361n4.setContentDescription(C3479b.m5405a(context7, i14));
                C3479b.m5406b(holder.m2361n());
            } else {
                holder.m2361n().setVisibility(4);
            }
        } else {
            holder.m2350c().setVisibility(4);
            holder.m2361n().setVisibility(0);
            C12357a c12357a3 = C12357a.f44236a;
            int i15 = this.f4211H;
            c12357a3.getClass();
            iM16312h = C12357a.m16312h(i15);
            if (iM16312h != 0) {
                TintableImageView tintableImageViewM2361n5 = holder.m2361n();
                AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f38470Q;
                tintableImageViewM2361n5.setImageDrawable(AppleMusicApplication.C10541a.m15193a().getDrawable(iM16312h));
                TintableImageView tintableImageViewM2361n6 = holder.m2361n();
                C3479b c3479b3 = C3479b.f11759a;
                Context context8 = holder.m2361n().getContext();
                C19981l.m26524f(context8, "getContext(...)");
                int i16 = this.f4211H;
                c3479b3.getClass();
                tintableImageViewM2361n6.setContentDescription(C3479b.m5405a(context8, i16));
                C3479b.m5406b(holder.m2361n());
            } else {
                holder.m2361n().setVisibility(4);
            }
        }
        if (mediaEntity.getContentType() != 1) {
            holder.m2351d().setVisibility(0);
            holder.m2351d().setChecked(mo2386N());
        } else {
            holder.m2351d().setVisibility(0);
            holder.m2351d().setChecked(mo2386N());
        }
        if (mo2383K()) {
            holder.m2350c().setVisibility(8);
        } else {
            holder.m2350c().setVisibility(8);
        }
        if (mediaEntity.getContentType() != 1) {
            holder.m2356i().setVisibility(0);
        } else {
            holder.m2356i().setVisibility(0);
        }
        holder.m2349b(imageAspectRatio, mo2385M());
    }

    /* JADX INFO: renamed from: K */
    public abstract boolean mo2383K();

    /* JADX INFO: renamed from: L */
    public abstract boolean mo2384L();

    /* JADX INFO: renamed from: M */
    public abstract boolean mo2385M();

    /* JADX INFO: renamed from: N */
    public abstract boolean mo2386N();
}
